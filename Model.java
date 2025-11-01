public class Model {
  private Viewer viewer;
  private String temp;

  public Model(Viewer viewer) {
    this.viewer = viewer;
    temp = "";
  }

  public void doAction(String command) {
    if (command.equals("1")) {
        temp = temp + "1";
    } else if (command.equals("2")) {
        temp = temp + "2";
    } else if (command.equals("3")) {
        temp = temp + "3";
    } else if (command.equals("4")) {
        temp = temp + "4";
    } else if (command.equals("5")) {
        temp = temp + "5";
    } else if (command.equals("6")) {
        temp = temp + "6";
    } else if (command.equals("7")) {
        temp = temp + "7";
    } else if (command.equals("8")) {
        temp = temp + "8";
    } else if (command.equals("9")) {
        temp = temp + "9";
    } else if (command.equals("0")) {
        temp = temp + "0";
    } else if (command.equals("+")) {
        temp = temp + "+";
    } else if (command.equals("-")) {
        temp = temp + "-";
    } else if (command.equals("*")) {
        temp = temp + "*";
    } else if (command.equals("/")) {
        temp = temp + "/";
    } else if (command.equals("C")) {
        temp = temp + "clear";
    } else if (command.equals("=")) {
        temp = temp + "=";;
    }

    viewer.update(temp);
  }
}
