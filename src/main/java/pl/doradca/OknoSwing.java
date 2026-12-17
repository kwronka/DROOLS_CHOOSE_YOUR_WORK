package pl.doradca;

import java.awt.Component;
import java.awt.Frame;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

public class OknoSwing implements Interfejs {

    @Override
    public <T> T pytaj(final String tytul, final String tresc, final Map<T, String> opcje,
                       final T domyslna, final String przycisk) {
        final List<T> wynik = new ArrayList<T>(1);
        uruchomNaEdt(new Runnable() {
            public void run() {
                final JDialog dialog = new JDialog((Frame) null, tytul, true);
                JPanel panel = nowyPanel();
                panel.add(etykieta("<html><body style='width:380px'>" + tresc + "</body></html>"));
                panel.add(javax.swing.Box.createVerticalStrut(10));

                ButtonGroup grupa = new ButtonGroup();
                final List<T> klucze = new ArrayList<T>();
                final List<JRadioButton> radia = new ArrayList<JRadioButton>();
                for (Map.Entry<T, String> wpis : opcje.entrySet()) {
                    boolean zaznaczony = domyslna != null && domyslna.equals(wpis.getKey());
                    JRadioButton r = new JRadioButton(wpis.getValue(), zaznaczony);
                    r.setAlignmentX(Component.LEFT_ALIGNMENT);
                    grupa.add(r);
                    klucze.add(wpis.getKey());
                    radia.add(r);
                    panel.add(r);
                }

                panel.add(javax.swing.Box.createVerticalStrut(10));
                JButton dalej = new JButton(przycisk);
                dalej.setAlignmentX(Component.LEFT_ALIGNMENT);
                dalej.addActionListener(new java.awt.event.ActionListener() {
                    public void actionPerformed(java.awt.event.ActionEvent e) {
                        for (int i = 0; i < radia.size(); i++) {
                            if (radia.get(i).isSelected()) {
                                wynik.add(klucze.get(i));
                            }
                        }
                        dialog.dispose();
                    }
                });
                panel.add(dalej);
                pokaz(dialog, panel, dalej);
            }
        });
        return wynik.isEmpty() ? null : wynik.get(0);
    }

    @Override
    public void pokazWynik(final String tytul, final String naglowek, final String nazwa,
                           final String opis, final String przycisk) {
        uruchomNaEdt(new Runnable() {
            public void run() {
                final JDialog dialog = new JDialog((Frame) null, tytul, true);
                JPanel panel = nowyPanel();
                panel.add(etykieta("<html><body style='width:380px'>" + naglowek + "</body></html>"));
                panel.add(javax.swing.Box.createVerticalStrut(8));
                panel.add(etykieta("<html><body style='width:380px'><h2>" + nazwa + "</h2><p>" + opis
                        + "</p></body></html>"));
                panel.add(javax.swing.Box.createVerticalStrut(10));
                JButton koniec = new JButton(przycisk);
                koniec.setAlignmentX(Component.LEFT_ALIGNMENT);
                koniec.addActionListener(new java.awt.event.ActionListener() {
                    public void actionPerformed(java.awt.event.ActionEvent e) {
                        dialog.dispose();
                    }
                });
                panel.add(koniec);
                pokaz(dialog, panel, koniec);
            }
        });
    }

    //  pomocnicze 

    private static JPanel nowyPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));
        return panel;
    }

    private static JLabel etykieta(String html) {
        JLabel l = new JLabel(html);
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        return l;
    }

    private static void pokaz(JDialog dialog, JPanel panel, JButton domyslny) {
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        dialog.setContentPane(panel);
        dialog.getRootPane().setDefaultButton(domyslny);
        dialog.pack();
        dialog.setLocationRelativeTo(null);
        dialog.setVisible(true); // blokuje do zamknięcia
    }

    private static void uruchomNaEdt(Runnable r) {
        try {
            if (SwingUtilities.isEventDispatchThread()) {
                r.run();
            } else {
                SwingUtilities.invokeAndWait(r);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
