package uniandes.dpoo.swing.interfaz.agregar;

import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;

import uniandes.dpoo.swing.interfaz.principal.VentanaPrincipal;

@SuppressWarnings("serial")
public class VentanaAgregarRestaurante extends JFrame
{
    private PanelEditarRestaurante panelDetalles;

    private PanelBotonesAgregar panelBotones;

    private PanelMapaAgregar panelMapa;

    private VentanaPrincipal ventanaPrincipal;

    public VentanaAgregarRestaurante( VentanaPrincipal principal )
    {
        this.ventanaPrincipal = principal;
        setLayout( new BorderLayout( ) );

        panelMapa = new PanelMapaAgregar( );
        add( panelMapa, BorderLayout.CENTER );

        panelDetalles = new PanelEditarRestaurante( );
        panelBotones = new PanelBotonesAgregar( this );
        JPanel pSur = new JPanel( new BorderLayout( ) );
        pSur.add( panelDetalles, BorderLayout.CENTER );
        pSur.add( panelBotones, BorderLayout.SOUTH );
        add( pSur, BorderLayout.SOUTH );

        pack( );
        setLocationRelativeTo( null );
        setDefaultCloseOperation( DISPOSE_ON_CLOSE );
        setResizable( false );
    }

    public void agregarRestaurante( )
    {
        String nombre = panelDetalles.getNombre( );
        int calificacion = panelDetalles.getCalificacion( );
        boolean visitado = panelDetalles.getVisitado( );
        int[] coords = panelMapa.getCoordenadas( );

        ventanaPrincipal.agregarRestaurante( nombre, calificacion, coords[0], coords[1], visitado );
        dispose( );
    }

    public void cerrarVentana( )
    {
        dispose( );
    }

}