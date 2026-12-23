public class Question05 {
    public static void main(String[] args) {

        int code = 5;

        int view = 1;
        int edit = 2;
        int delete = 4;

        if ((code & view) != 0) {
            System.out.print("View: Yes | ");
        } else {
            System.out.print("View: No | ");
        }

        if ((code & edit) != 0) {
            System.out.print("Edit: Yes | ");
        } else {
            System.out.print("Edit: No | ");
        }

        if ((code & delete) != 0) {
            System.out.print("Delete: Yes");
        } else {
            System.out.print("Delete: No");
        }
    }
}