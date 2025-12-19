class PASSENGERREQUEST {
    private final int startFloor;
    private final int finalFloor;
    private final DIRECTION direction;

    enum DIRECTION { UP, DOWN }

    public PASSENGERREQUEST(int startFloor, int finalFloor) {
        this.startFloor = startFloor;
        this.finalFloor = finalFloor;
        this.direction = finalFloor > startFloor ? DIRECTION.UP : DIRECTION.DOWN;
    }

    public int getStartFloor() {
        return startFloor;
    }

    public int getFinalFloor() {
        return finalFloor;
    }

    public DIRECTION getDirection() { 
        return direction; 
    }

    @Override
    public String toString() {
        return "Запрос{С " + startFloor + " до " + finalFloor + "}";
    }
}
