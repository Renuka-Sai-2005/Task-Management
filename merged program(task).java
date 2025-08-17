public class Main {

   
    static class TaskNode {
        String taskName;
        int priority;
        String status; 
        TaskNode next;
        TaskNode prev;

        TaskNode(String name, int priority, String status) {
            this.taskName = name;
            this.priority = priority;
            this.status = status;
            this.next = null;
            this.prev = null;
        }
    }

    
    static class DoublyTaskList {
        private TaskNode head;

        void addTask(String name, int priority, String status) {
            TaskNode newNode = new TaskNode(name, priority, status);
            if (head == null) {
                head = newNode;
            } else {
                TaskNode temp = head;
                while (temp.next != null) {
                    temp = temp.next;
                }
                temp.next = newNode;
                newNode.prev = temp;
            }
            System.out.println("Task added: " + name);
        }

        void showTasks() {
            TaskNode temp = head;
            System.out.println("\n--- Task List ---");
            while (temp != null) {
                System.out.println("[Task: \"" + temp.taskName + "\", Priority: " + temp.priority + ", Status: " + temp.status + "]");
                temp = temp.next;
            }
            System.out.println("------------------");
        }

        void deleteTask(String name) {
            TaskNode temp = head;
            while (temp != null) {
                if (temp.taskName.equalsIgnoreCase(name)) {
                    if (temp.prev != null) {
                        temp.prev.next = temp.next;
                    } else {
                        head = temp.next;
                    }
                    if (temp.next != null) {
                        temp.next.prev = temp.prev;
                    }
                    System.out.println("Task deleted: " + name);
                    return;
                }
                temp = temp.next;
            }
            System.out.println("Task not found: " + name);
        }

        void showStatistics() {
            int total = 0, completed = 0, pending = 0;
            TaskNode temp = head;
            while (temp != null) {
                total++;
                if ("completed".equalsIgnoreCase(temp.status)) {
                    completed++;
                } else if ("pending".equalsIgnoreCase(temp.status)) {
                    pending++;
                }
                temp = temp.next;
            }
            System.out.println("\n--- Task Statistics ---");
            System.out.println("Total Tasks   : " + total);
            System.out.println("Completed     : " + completed);
            System.out.println("Pending       : " + pending);
            System.out.println("------------------------");
        }
    }

    
    static class Account {
        String username;
        DoublyTaskList taskList;

        Account(String username) {
            this.username = username;
            this.taskList = new DoublyTaskList();
        }

        void addTask(String name, int priority, String status) {
            taskList.addTask(name, priority, status);
        }

        void showAllTasks() {
            System.out.println("\nUser: " + username);
            taskList.showTasks();
        }

        void showStats() {
            System.out.println("\nUser: " + username);
            taskList.showStatistics();
        }

        void deleteTask(String name) {
            taskList.deleteTask(name);
        }
    }
 // Main method
    public static void main(String[] args) {
        Account user1 = new Account("Alice");

        user1.addTask("Design", 2, "completed");
        user1.addTask("Testing", 1, "pending");
        user1.addTask("Deployment", 3, "pending");
        user1.addTask("Documentation", 2, "completed");
        user1.addTask("Review", 1, "pending");

        user1.showAllTasks();
        user1.showStats();

        user1.deleteTask("Testing");
        user1.showAllTasks();
        user1.showStats();
    }
}
