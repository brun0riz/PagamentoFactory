public class Veterinario {
    private final Animal animal;

    public Veterinario(Animal animal){
        this.animal = animal;
    }

    public void examinar(){
        animal.emitirSom();
    }
}
