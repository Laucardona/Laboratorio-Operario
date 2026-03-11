package Vistas;

import javax.swing.*;
import java.awt.event.*;

import Logica.*;
import Datos.*;

public class RegistroOperarioGUI extends JFrame implements ActionListener {

    JTextField txtDocumento, txtNombre, txtSueldo, txtAntiguedad;
    JLabel lblAumento, lblSueldoNuevo;

    JButton btnRegistrar, btnConsultar, btnListar, btnLimpiar;

    Procesos procesos = new Procesos();
    ModeloDatos modelo = new ModeloDatos();

    public RegistroOperarioGUI() {

        setTitle("Sistema Operarios");
        setSize(420,380);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel l1 = new JLabel("Documento");
        l1.setBounds(30,30,100,25);
        add(l1);

        txtDocumento = new JTextField();
        txtDocumento.setBounds(150,30,180,25);
        add(txtDocumento);

        JLabel l2 = new JLabel("Nombre");
        l2.setBounds(30,70,100,25);
        add(l2);

        txtNombre = new JTextField();
        txtNombre.setBounds(150,70,180,25);
        add(txtNombre);

        JLabel l3 = new JLabel("Sueldo");
        l3.setBounds(30,110,100,25);
        add(l3);

        txtSueldo = new JTextField();
        txtSueldo.setBounds(150,110,180,25);
        add(txtSueldo);

        JLabel l4 = new JLabel("Antiguedad");
        l4.setBounds(30,150,100,25);
        add(l4);

        txtAntiguedad = new JTextField();
        txtAntiguedad.setBounds(150,150,180,25);
        add(txtAntiguedad);

        JLabel l5 = new JLabel("Aumento");
        l5.setBounds(30,190,100,25);
        add(l5);

        lblAumento = new JLabel("");
        lblAumento.setBounds(150,190,180,25);
        add(lblAumento);

        JLabel l6 = new JLabel("Sueldo Nuevo");
        l6.setBounds(30,220,100,25);
        add(l6);

        lblSueldoNuevo = new JLabel("");
        lblSueldoNuevo.setBounds(150,220,180,25);
        add(lblSueldoNuevo);

        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(30,260,100,30);
        btnRegistrar.addActionListener(this);
        add(btnRegistrar);

        btnConsultar = new JButton("Consultar");
        btnConsultar.setBounds(140,260,100,30);
        btnConsultar.addActionListener(this);
        add(btnConsultar);

        btnListar = new JButton("Listar");
        btnListar.setBounds(250,260,100,30);
        btnListar.addActionListener(this);
        add(btnListar);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(140,300,100,30);
        btnLimpiar.addActionListener(this);
        add(btnLimpiar);
    }

    public void registrar() {

        Operario op = new Operario();

        op.setDocumento(txtDocumento.getText());
        op.setNombre(txtNombre.getText());
        op.setSueldo(Double.parseDouble(txtSueldo.getText()));
        op.setAntiguedad(Integer.parseInt(txtAntiguedad.getText()));

        procesos.calcularSueldoNuevo(op);

        boolean guardado = modelo.registrar(op);

        if(guardado) {

            lblAumento.setText(op.getAumento()+"%");
            lblSueldoNuevo.setText(op.getSueldoNuevo()+"");

            JOptionPane.showMessageDialog(null,"Empleado registrado");

        } else {

            JOptionPane.showMessageDialog(null,"Empleado ya existe");

        }
    }

    public void consultar() {

        Operario op = modelo.consultar(txtDocumento.getText());

        if(op != null) {

            txtNombre.setText(op.getNombre());
            txtSueldo.setText(op.getSueldo()+"");
            txtAntiguedad.setText(op.getAntiguedad()+"");

            lblAumento.setText(op.getAumento()+"%");
            lblSueldoNuevo.setText(op.getSueldoNuevo()+"");

        } else {

            JOptionPane.showMessageDialog(null,"Empleado no encontrado");

        }
    }

    public void limpiar() {

        txtDocumento.setText("");
        txtNombre.setText("");
        txtSueldo.setText("");
        txtAntiguedad.setText("");

        lblAumento.setText("");
        lblSueldoNuevo.setText("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource()==btnRegistrar) registrar();

        if(e.getSource()==btnConsultar) consultar();

        if(e.getSource()==btnListar) modelo.listar();

        if(e.getSource()==btnLimpiar) limpiar();
    }
}