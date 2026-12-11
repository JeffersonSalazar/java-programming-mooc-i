/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Jefferson
 */
public class Whistle {

    private String sound;

    public Whistle(String whistieSound) {
        this.sound = whistieSound;
    }

    public void sound() {
        System.out.println(this.sound);
    }

}
