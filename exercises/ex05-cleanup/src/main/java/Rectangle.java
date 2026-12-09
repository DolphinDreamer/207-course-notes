/**
 * A rectangle class with a width and a height in which you can scale the width, the height and
 * compare to other rectangles by height.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * The constructor of a rectangle; to set up an object's starting state.
   *
   * @param w - the width of the rectangle
   * @param h - the height of the rectangle
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Calculates the area of a rectangle based on width times height.
   *
   * @return - the area value of the rectangle
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle by multiplying both its width and height by a given factor.
   *
   * @param factor - the number to multiply each side by
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Compares the area of the current rectangle and another rectangle.
   *
   * @param other - an instance of another rectangle
   * @return - true if it's larger and false if it's smaller
   */
  public boolean isLargerThan(Rectangle other) {
    if (area() > other.area()) {
      return true;
    } else {
      return false;
    }
  }
}
