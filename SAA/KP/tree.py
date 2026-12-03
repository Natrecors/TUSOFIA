class TreeNode:
    def __init__(self, data):
        self.data = data
        self.left = None
        self.right = None
def print_tree(node, space=0):
    if node is None:
        return

    space += 5 

    print_tree(node.right, space)

    print(" " * (space - 5) + str(node.data))

    print_tree(node.left, space)

root = TreeNode(50)
root.left = TreeNode(30)
root.right = TreeNode(70)
root.left.left = TreeNode(20)
root.left.right = TreeNode(40)

print("Динамична визуализация на структурата")
print_tree(root)