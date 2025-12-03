class NinjaEmployee extends Employee implements NinjaActions {

    public Ninja ninja = new Ninja();

    NinjaEmployee(String name) {
        super(name);
    }

    @Override
    public void hide() {
        ninja.hide();
    }

    @Override
    public void attack() {
        ninja.attack();
    }
}
