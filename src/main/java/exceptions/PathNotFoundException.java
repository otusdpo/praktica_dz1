package exceptions;

public class PathNotFoundException extends RuntimeException {

    public PathNotFoundException() {
        super ("Path annotaion not found on page class");
    }
}
