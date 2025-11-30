package uniandes.dpoo.swing.interfaz.principal;

import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.ImageIcon;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;

import uniandes.dpoo.swing.mundo.Restaurante;

@SuppressWarnings("serial")
public class PanelDetallesRestaurante extends JPanel
{
    private JLabel labNombre;

    private JLabel labCalificacion;

    private JCheckBox chkVisitado;

    public PanelDetallesRestaurante( )
    {
        setLayout( new GridLayout( 3, 1 ) );

        JPanel nombre = new JPanel( new FlowLayout( FlowLayout.LEFT ) );
        nombre.add( new JLabel( "Nombre: " ) );
        labNombre = new JLabel( "" );
        nombre.add( labNombre );
        add( nombre );

        JPanel calificacion = new JPanel( new FlowLayout( FlowLayout.LEFT ) );
        calificacion.add( new JLabel( "Calificacion: " ) );
        labCalificacion = new JLabel( "" );
        calificacion.add( labCalificacion );
        add( calificacion );

        JPanel pVisitado = new JPanel( new FlowLayout( FlowLayout.LEFT ) );
        chkVisitado = new JCheckBox( "Visitado" );
        chkVisitado.setEnabled( false );
        pVisitado.add( chkVisitado );
        add( pVisitado );
    }

    private void actualizarRestaurante( String nombre, int calificacion, boolean visitado )
    {
        labNombre.setText( nombre );
        labCalificacion.setIcon( buscarIconoCalificacion( calificacion ) );
        chkVisitado.setSelected( visitado );
    }

    public void actualizarRestaurante( Restaurante r )
    {
        if( r != null )
        {
            this.actualizarRestaurante( r.getNombre( ), r.getCalificacion( ), r.isVisitado( ) );
        }
        else
        {
            labNombre.setText( "" );
            labCalificacion.setIcon( null );
            chkVisitado.setSelected( false );
        }
    }

    private ImageIcon buscarIconoCalificacion( int calificacion )
    {
        String imagen = "./imagenes/stars" + calificacion + ".png";
        return new ImageIcon( imagen );
    }
}