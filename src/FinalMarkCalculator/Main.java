/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FinalMarkCalculator;

import javax.swing.JOptionPane;
import rc.Learner;

public class Main {
    public static void main(String[] args) {
        // Create a learner object
        Learner learner = new Learner();

        // Get learner input
        getLearnerInput(learner);

        // Display final mark
        displayFinalMark(learner);
    }

    // Method to get learner input
    public static void getLearnerInput(Learner learner) {
        String fullName = JOptionPane.showInputDialog("Enter full name:");
        learner.setFullName(fullName);

        String subject = JOptionPane.showInputDialog("Enter subject:");
        learner.setSubject(subject);

        double assignmentMark = Double.parseDouble(JOptionPane.showInputDialog("Enter assignment mark:"));
        learner.setAssignmentMark(assignmentMark);

        double testMark = Double.parseDouble(JOptionPane.showInputDialog("Enter test mark:"));
        learner.setTestMark(testMark);

        double examMark = Double.parseDouble(JOptionPane.showInputDialog("Enter exam mark:"));
        learner.setExamMark(examMark);
    }

    // Method to display final mark
    public static void displayFinalMark(Learner learner) {
        double finalMark = learner.calcFinalMark();
        JOptionPane.showMessageDialog(null, "Final Mark: " + finalMark);
    }
    
}
