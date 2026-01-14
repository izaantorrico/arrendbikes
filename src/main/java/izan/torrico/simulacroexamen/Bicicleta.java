/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package izan.torrico.simulacroexamen;

/**
 *
 * @author torri
 */
public class Bicicleta {
    
    private String id;
    
    private boolean disponible;

    
    /**
     * Get the value of disponible
     *
     * @return the value of disponible
     */
    public boolean isDisponible() {
        return disponible;
    }

        private String tipo;

    /**
     * Get the value of tipo
     *
     * @return the value of tipo
     */
    public String getTipo() {
        return tipo;
    }

    /**
     * Set the value of tipo
     *
     * @param tipo new value of tipo
     */
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    /**
     * Set the value of disponible
     *
     * @param disponible new value of disponible
     */
    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public Bicicleta(String id, boolean disponible, String tipo) {
        this.id = id;
        this.disponible = disponible;
        this.tipo = tipo;
    }


    /**
     * Get the value of id
     *
     * @return the value of id
     */
    public String getId() {
        return id;
    }

    /**
     * Set the value of id
     *
     * @param id new value of id
     */
    public void setId(String id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Bicicleta{" + "id=" + id + ", disponible=" + disponible + '}';
    }
    
    

}
