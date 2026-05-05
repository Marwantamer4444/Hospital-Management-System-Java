package hospital.structures;

import hospital.model.Patient;

public class PatientBST {
    private Node root;

    private static class Node {
        Patient patient;
        Node left;
        Node right;

        Node(Patient patient) {
            this.patient = patient;
        }
    }

    public void addPatient(Patient patient) {
        root = addRecursive(root, patient);
    }

    private Node addRecursive(Node current, Patient patient) {
        if (current == null) {
            return new Node(patient);
        }

        if (patient.getPatientID() < current.patient.getPatientID()) {
            current.left = addRecursive(current.left, patient);
        } else if (patient.getPatientID() > current.patient.getPatientID()) {
            current.right = addRecursive(current.right, patient);
        }

        return current;
    }

    public Patient searchPatient(int patientID) {
        return searchRecursive(root, patientID);
    }

    private Patient searchRecursive(Node current, int patientID) {
        if (current == null) {
            return null;
        }

        if (patientID == current.patient.getPatientID()) {
            return current.patient;
        }

        if (patientID < current.patient.getPatientID()) {
            return searchRecursive(current.left, patientID);
        }

        return searchRecursive(current.right, patientID);
    }

    public int getSize() {
        return getSizeRecursive(root);
    }

    private int getSizeRecursive(Node node) {
        if (node == null) {
            return 0;
        }

        return 1 + getSizeRecursive(node.left) + getSizeRecursive(node.right);
    }

    public void displayPatients() {
        inOrderTraversal(root);
    }

    private void inOrderTraversal(Node node) {
        if (node != null) {
            inOrderTraversal(node.left);
            System.out.println(node.patient);
            inOrderTraversal(node.right);
        }
    }
}
