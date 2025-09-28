import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class BinaryTreeDepth {
    
    // Метод для нахождения глубины дерева
    public static int findMaxDepth(TreeNode node) {
        if (node == null) {
            return 0;
        }
        
        int leftDepth = findMaxDepth(node.left);
        int rightDepth = findMaxDepth(node.right);
        
        return 1 + Math.max(leftDepth, rightDepth);
    }
    
    // Метод для создания дерева из ввода пользователя
    public static TreeNode createTreeFromInput(Scanner scanner) {
        System.out.print("Введите узлы дерева через запятую: ");
        String input = scanner.nextLine().trim();
        String[] values = input.split(",");
        
        if (values.length == 0 || values[0].equals("null") || values[0].isEmpty()) {
            System.out.println("Создано пустое дерево.");
            return null;
        }
        
        try {
            // Создаем корень дерева
            TreeNode root = new TreeNode(Integer.parseInt(values[0].trim()));
            Queue<TreeNode> queue = new LinkedList<>();
            queue.offer(root);
            
            int index = 1;
            // Строим дерево
            while (!queue.isEmpty() && index < values.length) {
                TreeNode currentNode = queue.poll();
                
                // Левый потомок
                if (index < values.length && !values[index].trim().equals("null")) {
                    currentNode.left = new TreeNode(Integer.parseInt(values[index].trim()));
                    queue.offer(currentNode.left);
                }
                index++;
                
                // Правый потомок
                if (index < values.length && !values[index].trim().equals("null")) {
                    currentNode.right = new TreeNode(Integer.parseInt(values[index].trim()));
                    queue.offer(currentNode.right);
                }
                index++;
            }
            
            return root;
            
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: введите корректные числа!");
            return null;
        }
    }
    
    // Простой вывод дерева
    public static void printTreeSimple(TreeNode root) {
        if (root == null) {
            System.out.println("Дерево пустое");
            return;
        }
        
        System.out.println("Структура дерева:");
        printTreeHelper(root, 0);
        System.out.println();
    }
    
    private static void printTreeHelper(TreeNode node, int level) {
        if (node == null) return;
        
        // Отступы для уровня
        for (int i = 0; i < level; i++) {
            System.out.print("  ");
        }
        
        System.out.println(node.val);
        
        // Рекурсивно выводим потомков
        printTreeHelper(node.left, level + 1);
        printTreeHelper(node.right, level + 1);
    }
    
    public static void main(String[] args) {
        // Используем try-with-resources для автоматического закрытия Scanner
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Определение максимальной глубины бинарного дерева");
            System.out.println("==================================================");
            System.out.println();
            
            // Создаем дерево из ввода пользователя
            TreeNode root = createTreeFromInput(scanner);
            
            if (root != null) {
                // Показываем структуру дерева
                printTreeSimple(root);
                
                // Находим и выводим глубину
                int depth = findMaxDepth(root);
                System.out.println("Максимальная глубина дерева: " + depth);
            }
            
            System.out.println();
        }
    }
}