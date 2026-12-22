/*
 * Topic         : Inheritance & Method Overriding (super keyword)
 * Objective     : Subclass WhatsappV2 extending WhatsappV1 and overriding showStory().
 */
package oops.inheritance.whatsapp;

public class WhatsappV2 extends WhatsappV1 {
    @Override
    void showStory() {
        super.showStory();
        System.out.println("send emoji");
    }

    void showCom() {
        System.out.println("we can use community ");
    }

    void aiTool() {
        System.out.println("we can use meta ai ");
    }
}
