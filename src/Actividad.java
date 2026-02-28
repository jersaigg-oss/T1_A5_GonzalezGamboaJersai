import java.awt.*;
import java.awt.event.*;
import java.sql.Array;
import java.util.Arrays;

import javax.swing.*;


class VentanaInicio extends JFrame implements ActionListener {
	ConversorTemperatura convertirTem;
	JTextField cajaG;
	JComboBox<String> TemperaturaConvertir;
	JComboBox<String> TemperaturaResultado;
	JTextField cajaGradosR;

	public VentanaInicio() {
		getContentPane().setLayout(new FlowLayout());
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setTitle("Temperatura");
		setSize(300, 300);
		setLocationRelativeTo(null);
		setVisible(true);

		convertirTem = new ConversorTemperatura();

		JLabel txtConvertir = new JLabel("Convetir: ");
		add(txtConvertir);

		cajaG = new JTextField(5);
		add(cajaG);

		TemperaturaConvertir = new JComboBox<>();
		TemperaturaConvertir.addItem("Celsius");
		TemperaturaConvertir.addItem("Fahrenheit");
		TemperaturaConvertir.addItem("Kelvin");
		TemperaturaConvertir.addItem("Rankine");
		add(TemperaturaConvertir);
		TemperaturaConvertir.addActionListener(this);

		JLabel txt1 = new JLabel("A: ");
		add(txt1);

		TemperaturaResultado = new JComboBox<>();
		TemperaturaResultado.addItem("Celsius");
		TemperaturaResultado.addItem("Fahrenheit");
		TemperaturaResultado.addItem("Kelvin");
		TemperaturaResultado.addItem("Rankine");
		add(TemperaturaResultado);
		TemperaturaResultado.addActionListener(this);

		JLabel txt2 = new JLabel(" = ");
		add(txt2);

		cajaGradosR = new JTextField(5);
		add(cajaGradosR);
		
	}//public VentanaInicio

	public void actionPerformed(ActionEvent e) {
		try {
			double grados = Double.parseDouble(cajaG.getText());

			String seleccionTemperaturaConvertir = (String) TemperaturaConvertir.getSelectedItem();
			String seleccionTemperaturaResultado = (String) TemperaturaResultado.getSelectedItem();

			if (seleccionTemperaturaConvertir.equals("Celsius")) {
				if (seleccionTemperaturaResultado.equals("Fahrenheit")) {
					cajaGradosR.setText("");
					
					double fahrenheit = convertirTem.gradosCelsiusAF(grados);
					cajaGradosR.setText(String.valueOf(fahrenheit));
					
				} else if (seleccionTemperaturaResultado.equals("Kelvin")) {
					cajaGradosR.setText("");
					
					double kelvin = convertirTem.gradosCelsiusAK(grados);
					cajaGradosR.setText(String.valueOf(kelvin));
					
				} else if (seleccionTemperaturaResultado.equals("Rankine")) {
					cajaGradosR.setText("");
					
					double rankine = convertirTem.gradosCelsiusAR(grados);
					cajaGradosR.setText(String.valueOf(rankine));
					
				} else if (seleccionTemperaturaResultado.equals("Celsius")) {
					cajaGradosR.setText(cajaG.getText());
					
				}//if else
				
			} else if (seleccionTemperaturaConvertir.equals("Kelvin")) {
				if (seleccionTemperaturaResultado.equals("Celsius")) {
					cajaGradosR.setText("");
					
					double celsius = convertirTem.gradosKelvinAC(grados);
					cajaGradosR.setText(String.valueOf(celsius));
					
				} else if (seleccionTemperaturaResultado.equals("Fahrenheit")) {
					cajaGradosR.setText("");
					
					double fahrenheit = convertirTem.gradosKelvinAF(grados);
					cajaGradosR.setText(String.valueOf(fahrenheit));
					
				} else if (seleccionTemperaturaResultado.equals("Rankine")) {
					cajaGradosR.setText("");
					
					double rankine = convertirTem.gradosKelvinAR(grados);
					cajaGradosR.setText(String.valueOf(rankine));
					
				} else if (seleccionTemperaturaResultado.equals("Kelvin")) {
					cajaGradosR.setText(cajaG.getText());
					
				}//else if
			
			} else if (seleccionTemperaturaConvertir.equals("Fahrenheit")) {
				if (seleccionTemperaturaResultado.equals("Celsius")) {
					cajaGradosR.setText("");
					
					double celsius = convertirTem.gradosFahrenheitAC(grados);
					cajaGradosR.setText(String.valueOf(celsius));
					
				} else if (seleccionTemperaturaResultado.equals("Kelvin")) {
					cajaGradosR.setText("");
					
					double kelvin = convertirTem.gradosFahrenheitAK(grados);
					cajaGradosR.setText(String.valueOf(kelvin));
					
				} else if (seleccionTemperaturaResultado.equals("Rankine")) {
					cajaGradosR.setText("");
					
					double rankine = convertirTem.gradosFahrenheitAR(grados);
					cajaGradosR.setText(String.valueOf(rankine));
					
				} else if (seleccionTemperaturaResultado.equals("Fahrenheit")) {
					cajaGradosR.setText(cajaG.getText());
					
				}//else if
				
			} else if (seleccionTemperaturaConvertir.equals("Rankine")) {
				if (seleccionTemperaturaResultado.equals("Celsius")) {
					cajaGradosR.setText("");
					
					double celsius = convertirTem.gradosRankineAC(grados);
					cajaGradosR.setText(String.valueOf(celsius));
					
				} else if (seleccionTemperaturaResultado.equals("Fahrenheit")) {
					cajaGradosR.setText("");
					
					double fahrenheit = convertirTem.gradosRankineAF(grados);
					cajaGradosR.setText(String.valueOf(fahrenheit));
					
				} else if (seleccionTemperaturaResultado.equals("Kelvin")) {
					cajaGradosR.setText("");
					
					double kelvin = convertirTem.gradosRankineAK(grados);
					cajaGradosR.setText(String.valueOf(kelvin));
					
				} else if (seleccionTemperaturaResultado.equals("Rankine")) {
					cajaGradosR.setText(cajaG.getText());
				
				}//else if
				
			}//else if
			
		} catch (NumberFormatException ex) {
			cajaGradosR.setText(" ");
		}//try catch
		
	}//actionPerformed
	
}//class VentanaInicio




public class Actividad {
	public static void main(String[] args) {
		
		SwingUtilities.invokeLater(new Runnable() {
			@Override
			public void run() {
				// TODO Auto-generated method stub
				new  VentanaInicio();
			}
		});
		
		
	}// main

}
