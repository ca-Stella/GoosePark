package project.net;

public class TestObserver implements Observer {

    private final Object data;

    public TestObserver(Object data) {
        this.data = data;
    }


    /**
     * @param message
     */
    @Override
    public void update(Message message) {
    }
}
