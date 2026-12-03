from collections import deque
from datetime import datetime
import re


class BruteForceDetector:
    def __init__(self, max_attempts=5, window_seconds=60):
        self.max_attempts = max_attempts
        self.window_seconds = window_seconds
        self.ip_windows = {}
        self.total_failed = {}
        self.blocked_ips = {}

    def _parse_line(self, line):
        pattern = r"^(\d{2}-\d{2}-\d{4} \d{2}:\d{2}:\d{2}) \[(FAILED|SUCCESS)\] user=\S+ ip=(\d+\.\d+\.\d+\.\d+)$"
        match = re.match(pattern, line.strip())
        if not match:
            return None

        time_str, status, ip = match.groups()
        if any(int(octet) > 255 for octet in ip.split(".")):
            return None

        timestamp = int(datetime.strptime(time_str, "%d-%m-%Y %H:%M:%S").timestamp())
        return timestamp, status, ip, time_str

    def process_logs(self, log_lines):
        for line in log_lines:
            parsed = self._parse_line(line)
            if not parsed:
                continue

            timestamp, status, ip, time_str = parsed
            if status != "FAILED":
                continue

            self.total_failed[ip] = self.total_failed.get(ip, 0) + 1

            if ip not in self.ip_windows:
                self.ip_windows[ip] = deque()

            window = self.ip_windows[ip]
            window.append(timestamp)

            while window and (timestamp - window[0]) > self.window_seconds:
                window.popleft()

            if len(window) >= self.max_attempts and ip not in self.blocked_ips:
                self.blocked_ips[ip] = time_str
                print(f"[ALERT] {time_str} | Brute-Force от {ip} ({len(window)} опита за <= {self.window_seconds}s) -> БЛОКИРАН")

    def quicksort_attackers(self, items):
        if len(items) <= 1:
            return items

        pivot = items[len(items) // 2][1]
        greater = [x for x in items if x[1] > pivot]
        equal   = [x for x in items if x[1] == pivot]
        less    = [x for x in items if x[1] < pivot]

        return self.quicksort_attackers(greater) + equal + self.quicksort_attackers(less)

    def print_report(self):
        print("\n" + "=" * 68)
        print(f"SOC ДОКЛАД | Уникални IP-та: {len(self.total_failed)} | Блокирани: {len(self.blocked_ips)}")
        print("=" * 68)

        sorted_stats = self.quicksort_attackers(list(self.total_failed.items()))
        print(f"{'IP Адрес':<16} | {'Опити':<6} | {'Графика':<12} | {'Статус'}")
        print("-" * 68)
        for ip, count in sorted_stats:
            bar = "█" * min(count, 12)
            status = f"BLOCKED ({self.blocked_ips[ip]})" if ip in self.blocked_ips else "OK (под прага)"
            print(f"{ip:<16} | {count:<6} | {bar:<12} | {status}")


if __name__ == "__main__":
    sample_logs = [
        "25-11-2026 10:00:01 [FAILED] user=root ip=185.220.101.4",
        "25-11-2026 10:00:05 [FAILED] user=admin ip=192.168.1.15",
        "25-11-2026 10:00:10 [FAILED] user=root ip=185.220.101.4",
        "25-11-2026 10:00:14 [FAILED] user=root ip=185.220.101.4",
        "25-11-2026 10:00:18 [FAILED] user=root ip=185.220.101.4",
        "25-11-2026 10:00:22 [FAILED] user=root ip=185.220.101.4",
        "25-11-2026 10:00:25 [FAILED] user=root ip=185.220.101.4",
        "25-11-2026 10:01:30 [FAILED] user=ivan ip=192.168.1.15",
        "25-11-2026 10:01:35 [SUCCESS] user=ivan ip=192.168.1.15",
        "25-11-2026 10:02:00 [FAILED] user=test ip=45.95.147.22",
        "25-11-2026 10:02:02 [FAILED] user=test ip=45.95.147.22",
        "25-11-2026 10:02:04 [FAILED] user=test ip=45.95.147.22",
        "25-11-2026 10:02:06 [FAILED] user=test ip=45.95.147.22",
        "25-11-2026 10:02:08 [FAILED] user=test ip=45.95.147.22",
        "25-11-2026 10:02:10 [FAILED] user=guest ip=999.999.1.1",
    ]

    detector = BruteForceDetector(max_attempts=5, window_seconds=60)
    print("Стартиране на анализ на логовете:\n")
    detector.process_logs(sample_logs)
    detector.print_report()