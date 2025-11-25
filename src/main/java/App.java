//
// Utilisation nominale des classes td3.Buffer, Killring et td3.Editor
//
////////////////////////////////////////////////////////////////

import fr.einfolearning.tp2.metiers.EmacsKillRing;
import fr.einfolearning.tp2.metiers.TextBuffer;
import fr.einfolearning.tp2.metiers.TextEditor;
import fr.einfolearning.tp2.metiers.exceptions.EmacsKillRingOverflowException;

import fr.einfolearning.tp2.utilitaires.EmacsAnalyze;

public class App {

    public static void main(String[] args) {
        

        try {

            String initialText = "je suis un editeur de texte";
            TextEditor editor = new TextEditor(initialText);
            System.out.println("### 1. Initialisation : " + initialText + " ###");

            EmacsAnalyze.dumpTextEditor(editor, true, true);


            editor.setMark(3);
            editor.setCursor(7);
            editor.killRingBackup();

            System.out.println("\n### 2. Sauvegarde (Copie) de \"suis\" ###");
            EmacsAnalyze.dumpTextEditor(editor, true, false);


            editor.setMark(11);
            editor.setCursor(18);
            editor.killSection();

            System.out.println("\n### 3. Coupe de \"editeur\" (killSection) ###");
            EmacsAnalyze.dumpTextEditor(editor, true, false);


            editor.setCursor(8);
            editor.yank();

            System.out.println("\n### 4. Insertion (Coller 1) de \"editeur\" (yank) ###");
            EmacsAnalyze.dumpTextEditor(editor, true, false);


            editor.yankPop();

            System.out.println("\n### 5. Remplacement (Coller 2) par \"suis\" (yankPop) ###");
            EmacsAnalyze.dumpTextEditor(editor, true, false);


        } catch (EmacsKillRingOverflowException e) {
            System.err.println("Erreur : Le Tampon Circulaire (KillRing) a débordé : " + e.getMessage());
        } catch (IllegalAccessException e) {
            System.err.println("Erreur : Opération de Coller (yank/yankPop) illégale : " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Erreur inattendue : " + e.getMessage());
        }
    }
}
