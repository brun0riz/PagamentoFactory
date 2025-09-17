public class AnimalFactory {

    public static Animal novoAnimal(String animal){
        if(animal.equalsIgnoreCase("gato")){
            return new Gato();
        } else if (animal.equalsIgnoreCase("cachorro")) {
            return new Cachorro();
        }else{
            throw new IllegalArgumentException("Tipo de animal inválido");
        }
    }
}
