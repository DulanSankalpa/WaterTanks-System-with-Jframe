/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Demo;

import java.util.ArrayList;

/**
 *
 * @author user
 */
public class WaterLavelObeseveble {
    private ArrayList <WaterLabelObsever>obsever=new ArrayList<>();
    private int waterlavel;
    
    public void addWaterLavelObsever(WaterLabelObsever waterlavelobsever){
        obsever.add(waterlavelobsever);
    }
    public void removeWaterLavel(WaterLabelObsever waterlavelobsever){
        obsever.remove(waterlavelobsever);
    }
    public void NotifyObsever(){
        for (WaterLabelObsever waterLabelObsever : obsever) {
            waterLabelObsever.Update(waterlavel);
        }
        
    }
    public void setWaterlavel(int waterlavel){
        if(this.waterlavel!=waterlavel){
            this.waterlavel=waterlavel;
            NotifyObsever();
        }
        
    }
}
