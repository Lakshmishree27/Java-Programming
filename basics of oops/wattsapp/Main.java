/*
 * Topic         : Inheritance & Method Overriding (super keyword)
 * Objective     : Run WhatsappV2 methods demonstrating inherited and overridden behavior.
 * Sample Output :
 * used to see stories
 * send emoji
 * video and audio call
 * we can use meta ai
 */
package oops.inheritance.whatsapp;

public class Main {
    public static void main(String[] args) {
        WhatsappV2 wV1 = new WhatsappV2();
        wV1.showStory();
        wV1.call();
        wV1.aiTool();
    }
}
