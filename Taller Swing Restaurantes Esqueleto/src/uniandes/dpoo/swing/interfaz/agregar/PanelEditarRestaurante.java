package uniandes.dpoo.swing.interfaz.agregar;

import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

@SuppressWarnings("serial")
public class PanelEditarRestaurante extends JPanel
{
    /**
     * El campo para que el usuario ingrese el nombre del restaurante
     */
    private JTextField txtNombre;
    /**
     * Un selector (JComboBox) para que el usuario seleccione la calificacion (1 a 5) del restaurante
     */
    private JComboBox<String> cbbCalificacion;
    private JComboBox<String> cbbVisitado;

    public PanelEditarRestaurante( )
    {
        setLayout( new GridLayout( 3, 1 ) );

        JPanel nombre = new JPanel( new FlowLayout( FlowLayout.LEFT ) );
        nombre.add( new JLabel( "Nombre: " ) );
        txtNombre = new JTextField( 20 );
        nombre.add( txtNombre );
        add( nombre );

        JPanel calificacion = new JPanel( new FlowLayout( FlowLayout.LEFT ) );
        calificacion.add( new JLabel( "Calificacion: " ) );
        cbbCalificacion = new JComboBox<>( new String[]{ "1", "2", "3", "4", "5" } );
        cbbCalificacion.setSelectedIndex( 0 );
        calificacion.add( cbbCalificacion );
        add( calificacion );

        JPanel visitado = new JPanel( new FlowLayout( FlowLayout.LEFT ) );
        visitado.add( new JLabel( "Visitado: " ) );
        cbbVisitado = new JComboBox<>( new String[]{ "No", "Si" } );
        cbbVisitado.setSelectedIndex( 0 );
        visitado.add( cbbVisitado );
        add( visitado );
    }

    public boolean getVisitado( )
    {
        String seleccion = ( String )cbbVisitado.getSelectedItem( );
        return "Si".equalsIgnoreCase( seleccion );
    }

    public int getCalificacion( )
    {
        String calif = ( String )cbbCalificacion.getSelectedItem( );
        return Integer.parseInt( calif );
    }

    public String getNombre( )
    {
        return txtNombre.getText( );
    }
}