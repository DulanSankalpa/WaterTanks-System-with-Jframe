/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Demo;

/**
 *
 * @author user
 */
public class StartMain {
    public static void main(String[] args) {
        WaterLavelObeseveble w=new WaterLavelObeseveble();
        w.addWaterLavelObsever(new Alarm());
        w.addWaterLavelObsever(new Alarm());
        w.addWaterLavelObsever(new Display());
        new WaterTank(w).setVisible(true);
    }
}
