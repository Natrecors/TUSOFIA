class Node:
    def __init__(self, data):
        self.data = data
        self.prev = None
        self.next = None

def has_cycle(head):
    if head is None:
        return False
    
    slow = head
    fast = head
    
    while fast is not None and fast.next is not None:
        slow = slow.next
        fast = fast.next.next
        
        if slow == fast:
            return True
            
    return False

node1 = Node(10)
node2 = Node(20)
node3 = Node(30)

node1.next = node2
node2.prev = node1
node2.next = node3
node3.prev = node2

node3.next = node2
node2.prev = node3

print("Анализ на списъка. Намерен ли е цикъл?", has_cycle(node1))