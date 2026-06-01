class Candidate {
    int candidateId;
    String name;
    String jobTitle;
    int height;
    Candidate left, right;

    Candidate(int candidateId, String name, String jobTitle) {
        this.candidateId = candidateId;
        this.name = name;
        this.jobTitle = jobTitle;
        this.height = 1;
    }
}

class AVLTree {

    int height(Candidate N) {
        if (N == null)
            return 0;
        return N.height;
    }

    int getBalance(Candidate N) {
        if (N == null)
            return 0;
        return height(N.left) - height(N.right);
    }

    Candidate rightRotate(Candidate y) {
        Candidate x = y.left;
        Candidate T2 = x.right;

        x.right = y;
        y.left = T2;

        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        return x;
    }

    Candidate leftRotate(Candidate x) {
        Candidate y = x.right;
        Candidate T2 = y.left;

        y.left = x;
        x.right = T2;

        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        return y;
    }

    Candidate insert(Candidate node, int id, String name, String jobTitle) {

        if (node == null)
            return new Candidate(id, name, jobTitle);

        if (id < node.candidateId)
            node.left = insert(node.left, id, name, jobTitle);
        else if (id > node.candidateId)
            node.right = insert(node.right, id, name, jobTitle);
        else
            return node;

        node.height = 1 + Math.max(height(node.left), height(node.right));

        int balance = getBalance(node);

        // LL Rotation
        if (balance > 1 && id < node.left.candidateId)
            return rightRotate(node);

        // RR Rotation
        if (balance < -1 && id > node.right.candidateId)
            return leftRotate(node);

        // LR Rotation
        if (balance > 1 && id > node.left.candidateId) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // RL Rotation
        if (balance < -1 && id < node.right.candidateId) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    Candidate search(Candidate root, int id) {

        if (root == null || root.candidateId == id)
            return root;

        if (id < root.candidateId)
            return search(root.left, id);

        return search(root.right, id);
    }

    void inorder(Candidate root) {

        if (root != null) {

            inorder(root.left);

            System.out.println(
                    root.candidateId + " - "
                            + root.name + " - "
                            + root.jobTitle);

            inorder(root.right);
        }
    }
}

public class JobMatchAVL {

    public static void main(String[] args) {

        AVLTree tree = new AVLTree();
        Candidate root = null;

        // Insert Candidate Records
        root = tree.insert(root, 105, "Rahul Sharma", "Software Engineer");
        root = tree.insert(root, 102, "Priya Reddy", "Data Analyst");
        root = tree.insert(root, 108, "Arjun Kumar", "Web Developer");
        root = tree.insert(root, 101, "Sneha Patel", "UI/UX Designer");
        root = tree.insert(root, 110, "Kiran Rao", "Java Developer");
        root = tree.insert(root, 103, "Neha Singh", "Data Scientist");
        root = tree.insert(root, 107, "Akash Verma", "Full Stack Developer");

        System.out.println("=================================");
        System.out.println(" JOBMATCH RECRUITMENT SYSTEM");
        System.out.println("=================================");

        System.out.println("\nSorted Candidate List:");
        tree.inorder(root);

        System.out.println("\nSearching Candidate ID: 107");

        Candidate result = tree.search(root, 107);

        if (result != null) {
            System.out.println("\nCandidate Found:");
            System.out.println("ID: " + result.candidateId);
            System.out.println("Name: " + result.name);
            System.out.println("Job Title: " + result.jobTitle);
        } else {
            System.out.println("Candidate Not Found");
        }
    }
}