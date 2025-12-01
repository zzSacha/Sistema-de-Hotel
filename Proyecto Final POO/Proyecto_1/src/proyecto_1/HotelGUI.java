package Proyecto_1;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class HotelGUI extends JFrame {

    // Credenciales del dueño
    private static final String DUENIO_USER = "sacha";
    private static final String DUENIO_PASS = "cianuro123";

    private HotelSystem hotel;
    private AutoServicio autoServicio;

    private CardLayout cardLayout;
    private JPanel panelPrincipal;

    private Administrador adminActual;
    private Recepcionista recepActual;
    private Estadia estadiaActualAutoServicio;

    // Modelos de listas
    private DefaultListModel<String> modeloHabitaciones;
    private DefaultListModel<String> modeloEmpleados;
    private DefaultListModel<String> modeloHuespedes;
    private DefaultListModel<String> modeloServicios;
    private DefaultListModel<String> modeloReservasEmpleado;
    private DefaultListModel<String> modeloEstadiasEmpleado;

    // Cachés reservas/estadías (para mapear índice de lista -> objeto)
    private List<Reserva> reservasEmpleadoCache = new ArrayList<>();
    private List<Estadia> estadiasEmpleadoCache = new ArrayList<>();

    public HotelGUI() {
        hotel = new HotelSystem();
        autoServicio = new AutoServicio(hotel);

        // Cuentas demo
        Administrador adminDemo = new Administrador("12345678", "Carlos", "Tinoco", "carlitos", "1234", hotel);
        Recepcionista recepDemo = new Recepcionista("87654321", "Daniella", "Islas", "reprobada", "1111", hotel);
        hotel.agregarEmpleado(adminDemo);
        hotel.agregarEmpleado(recepDemo);

        inicializarVentana();
        inicializarPaneles();
    }

    private void inicializarVentana() {
        setTitle("Sistema de Hotel - Interfaz");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void inicializarPaneles() {
        cardLayout = new CardLayout();
        panelPrincipal = new JPanel(cardLayout);

        modeloHabitaciones = new DefaultListModel<>();
        modeloEmpleados = new DefaultListModel<>();
        modeloHuespedes = new DefaultListModel<>();
        modeloServicios = new DefaultListModel<>();
        modeloReservasEmpleado = new DefaultListModel<>();
        modeloEstadiasEmpleado = new DefaultListModel<>();

        JPanel panelRol = crearPanelSeleccionRol();
        JPanel panelAuthAdmin = crearPanelAuth("Administrador");
        JPanel panelAuthEmpleado = crearPanelAuth("Empleado");
        JPanel panelAutoServicio = crearPanelAutoServicio();
        JPanel panelMenuAdmin = crearPanelMenuAdmin();
        JPanel panelMenuEmpleado = crearPanelMenuEmpleado();
        JPanel panelHabitaciones = crearPanelHabitaciones();
        JPanel panelEmpleados = crearPanelEmpleados();
        JPanel panelServicios = crearPanelServicios();
        JPanel panelRegHuesped = crearPanelRegistrarHuesped();
        JPanel panelListaHuespedes = crearPanelListaHuespedes();
        JPanel panelReservasEmpleado = crearPanelReservasEmpleado();
        JPanel panelEstadiasEmpleado = crearPanelEstadiasEmpleado();

        panelPrincipal.add(panelRol, "ROL");
        panelPrincipal.add(panelAuthAdmin, "AUTH_ADMIN");
        panelPrincipal.add(panelAuthEmpleado, "AUTH_EMPLEADO");
        panelPrincipal.add(panelAutoServicio, "AUTOSERVICIO");
        panelPrincipal.add(panelMenuAdmin, "MENU_ADMIN");
        panelPrincipal.add(panelMenuEmpleado, "MENU_EMPLEADO");
        panelPrincipal.add(panelHabitaciones, "HABITACIONES");
        panelPrincipal.add(panelEmpleados, "EMPLEADOS");
        panelPrincipal.add(panelServicios, "SERVICIOS");
        panelPrincipal.add(panelRegHuesped, "REG_HUESPED");
        panelPrincipal.add(panelListaHuespedes, "LISTA_HUESPEDES");
        panelPrincipal.add(panelReservasEmpleado, "RESERVAS_EMPLEADO");
        panelPrincipal.add(panelEstadiasEmpleado, "ESTADIAS_EMPLEADO");

        add(panelPrincipal);
        cardLayout.show(panelPrincipal, "ROL");
    }

   
    // PANEL: Selección de Rol
   
    private JPanel crearPanelSeleccionRol() {
        JPanel panel = new JPanel(new BorderLayout());

        JLabel titulo = new JLabel("Sistema de Hotel - Seleccione un modo de acceso", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        panel.add(titulo, BorderLayout.NORTH);

        JPanel centro = new JPanel(new GridLayout(3, 1, 10, 10));

        JButton btnAdmin = new JButton("Administrador");
        JButton btnEmpleado = new JButton("Recepcionista");
        JButton btnAutoServicio = new JButton("AutoServicio (Huésped)");

        centro.add(btnAdmin);
        centro.add(btnEmpleado);
        centro.add(btnAutoServicio);

        panel.add(centro, BorderLayout.CENTER);

        btnAdmin.addActionListener(e -> cardLayout.show(panelPrincipal, "AUTH_ADMIN"));
        btnEmpleado.addActionListener(e -> cardLayout.show(panelPrincipal, "AUTH_EMPLEADO"));
        btnAutoServicio.addActionListener(e -> cardLayout.show(panelPrincipal, "AUTOSERVICIO"));

        return panel;
    }

    // PANEL: Auth (Registro + Login)
  
    private JPanel crearPanelAuth(String rol) {
        JPanel panel = new JPanel(new BorderLayout());

        JLabel titulo = new JLabel("Acceso " + rol, SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        panel.add(titulo, BorderLayout.NORTH);

        JTabbedPane pestañas = new JTabbedPane();

        // LOGIN
        JPanel panelLogin = new JPanel(new GridLayout(4, 2, 5, 5));
        JTextField txtUsuarioLogin = new JTextField();
        JPasswordField txtPasswordLogin = new JPasswordField();
        JButton btnLogin = new JButton("Iniciar sesión");
        JButton btnVolverRol1 = new JButton("Volver");

        panelLogin.add(new JLabel("Usuario:"));
        panelLogin.add(txtUsuarioLogin);
        panelLogin.add(new JLabel("Contraseña:"));
        panelLogin.add(txtPasswordLogin);
        panelLogin.add(btnVolverRol1);
        panelLogin.add(btnLogin);

        pestañas.addTab("Iniciar sesión", panelLogin);

        // REGISTRO
        JPanel panelRegistro = new JPanel(new GridLayout(9, 2, 5, 5));
        JTextField txtDniReg = new JTextField();
        JTextField txtNombreReg = new JTextField();
        JTextField txtApellidoReg = new JTextField();
        JTextField txtUsuarioReg = new JTextField();
        JPasswordField txtPasswordReg = new JPasswordField();
        JTextField txtUsuarioAut = new JTextField();
        JPasswordField txtPasswordAut = new JPasswordField();
        JButton btnRegistrar = new JButton("Registrar " + rol);
        JButton btnVolverRol2 = new JButton("Volver");

        panelRegistro.add(new JLabel("DNI:"));
        panelRegistro.add(txtDniReg);
        panelRegistro.add(new JLabel("Nombre:"));
        panelRegistro.add(txtNombreReg);
        panelRegistro.add(new JLabel("Apellido:"));
        panelRegistro.add(txtApellidoReg);
        panelRegistro.add(new JLabel("Usuario nuevo:"));
        panelRegistro.add(txtUsuarioReg);
        panelRegistro.add(new JLabel("Contraseña nueva:"));
        panelRegistro.add(txtPasswordReg);

        if ("Administrador".equals(rol)) {
            panelRegistro.add(new JLabel("Usuario del dueño:"));
            panelRegistro.add(txtUsuarioAut);
            panelRegistro.add(new JLabel("Contraseña del dueño:"));
            panelRegistro.add(txtPasswordAut);
        } else {
            panelRegistro.add(new JLabel("Usuario autorizador (dueño o admin):"));
            panelRegistro.add(txtUsuarioAut);
            panelRegistro.add(new JLabel("Contraseña autorizador:"));
            panelRegistro.add(txtPasswordAut);
        }

        panelRegistro.add(btnVolverRol2);
        panelRegistro.add(btnRegistrar);

        pestañas.addTab("Registrarse", panelRegistro);

        panel.add(pestañas, BorderLayout.CENTER);

        // Volver
        btnVolverRol1.addActionListener(e -> cardLayout.show(panelPrincipal, "ROL"));
        btnVolverRol2.addActionListener(e -> cardLayout.show(panelPrincipal, "ROL"));

        // LOGIN
        btnLogin.addActionListener(e -> {
            String usuario = txtUsuarioLogin.getText().trim();
            String password = new String(txtPasswordLogin.getPassword());

            if (usuario.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(panel, "Complete usuario y contraseña.");
                return;
            }

            Empleado emp = buscarEmpleadoPorCredenciales(usuario, password, rol);

            if (emp == null) {
                JOptionPane.showMessageDialog(panel, "Credenciales incorrectas o rol equivocado.");
            } else {
                if ("Administrador".equals(rol)) {
                    adminActual = (Administrador) emp;
                    JOptionPane.showMessageDialog(panel, "Bienvenido, " + adminActual.getNombre());
                    cardLayout.show(panelPrincipal, "MENU_ADMIN");
                } else {
                    recepActual = (Recepcionista) emp;
                    JOptionPane.showMessageDialog(panel, "Bienvenido, " + recepActual.getNombre());
                    cardLayout.show(panelPrincipal, "MENU_EMPLEADO");
                }
            }
        });

        // REGISTRO
        btnRegistrar.addActionListener(e -> {
            String dni = txtDniReg.getText().trim();
            String nombre = txtNombreReg.getText().trim();
            String apellido = txtApellidoReg.getText().trim();
            String usuario = txtUsuarioReg.getText().trim();
            String password = new String(txtPasswordReg.getPassword());
            String usuarioAut = txtUsuarioAut.getText().trim();
            String passwordAut = new String(txtPasswordAut.getPassword());

            if (dni.isEmpty() || nombre.isEmpty() || apellido.isEmpty()
                    || usuario.isEmpty() || password.isEmpty()
                    || usuarioAut.isEmpty() || passwordAut.isEmpty()) {
                JOptionPane.showMessageDialog(panel, "Complete todos los campos, incluyendo autorización.");
                return;
            }

            boolean autorizado = false;

            if ("Administrador".equals(rol)) {
                if (usuarioAut.equals(DUENIO_USER) && passwordAut.equals(DUENIO_PASS)) {
                    autorizado = true;
                }
                if (!autorizado) {
                    JOptionPane.showMessageDialog(panel, "Solo el dueño puede registrar administradores.");
                    return;
                }
                try {
                    Administrador nuevo = new Administrador(dni, nombre, apellido, usuario, password, hotel);
                    hotel.agregarEmpleado(nuevo);
                    JOptionPane.showMessageDialog(panel, "Administrador registrado correctamente.");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(panel, "Error al registrar: " + ex.getMessage());
                }
            } else {
                // Empleado: dueño o cualquier admin
                if (usuarioAut.equals(DUENIO_USER) && passwordAut.equals(DUENIO_PASS)) {
                    autorizado = true;
                } else {
                    for (Empleado em : hotel.getEmpleados()) {
                        if (em instanceof Administrador) {
                            if (em.getUsuario().equals(usuarioAut) &&
                                em.getPassword().equals(passwordAut)) {
                                autorizado = true;
                                break;
                            }
                        }
                    }
                }
                if (!autorizado) {
                    JOptionPane.showMessageDialog(panel, "Debe autorizar un Administrador o el dueño.");
                    return;
                }
                try {
                    Recepcionista nuevo = new Recepcionista(dni, nombre, apellido, usuario, password, hotel);
                    hotel.agregarEmpleado(nuevo);
                    JOptionPane.showMessageDialog(panel, "Empleado registrado correctamente.");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(panel, "Error al registrar: " + ex.getMessage());
                }
            }
        });

        return panel;
    }

    private Empleado buscarEmpleadoPorCredenciales(String usuario, String password, String rol) {
        for (Empleado e : hotel.getEmpleados()) {
            if (e.getUsuario().equals(usuario) && e.getPassword().equals(password)
                    && "Activado".equalsIgnoreCase(e.getEstado())) {
                if ("Administrador".equals(rol) && e instanceof Administrador) return e;
                if ("Empleado".equals(rol) && e instanceof Recepcionista) return e;
            }
        }
        return null;
    }

  
    // PANEL: AutoServicio
  
    private JPanel crearPanelAutoServicio() {
        JPanel panel = new JPanel(new BorderLayout());

        JLabel titulo = new JLabel("AutoServicio", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        panel.add(titulo, BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();

        // TAB 1: Registrar huésped
        JPanel tabRegHuesped = new JPanel(new GridLayout(6, 2, 5, 5));
        JTextField txtDni = new JTextField();
        JTextField txtNombre = new JTextField();
        JTextField txtApellido = new JTextField();
        JTextField txtTelefono = new JTextField();
        JButton btnRegistrarHuesped = new JButton("Registrar huésped");
        JButton btnVolver = new JButton("Volver");

        tabRegHuesped.add(new JLabel("DNI:"));
        tabRegHuesped.add(txtDni);
        tabRegHuesped.add(new JLabel("Nombre:"));
        tabRegHuesped.add(txtNombre);
        tabRegHuesped.add(new JLabel("Apellido:"));
        tabRegHuesped.add(txtApellido);
        tabRegHuesped.add(new JLabel("Teléfono:"));
        tabRegHuesped.add(txtTelefono);
        tabRegHuesped.add(btnVolver);
        tabRegHuesped.add(btnRegistrarHuesped);

        btnVolver.addActionListener(e -> cardLayout.show(panelPrincipal, "ROL"));

        btnRegistrarHuesped.addActionListener(e -> {
            String dni = txtDni.getText().trim();
            String nombre = txtNombre.getText().trim();
            String apellido = txtApellido.getText().trim();
            String telefono = txtTelefono.getText().trim();

            if (dni.isEmpty() || nombre.isEmpty() || apellido.isEmpty() || telefono.isEmpty()) {
                JOptionPane.showMessageDialog(panel, "Complete todos los campos.");
                return;
            }

            boolean ok = autoServicio.registrarHuesped(dni, nombre, apellido, telefono);
            if (ok) {
                JOptionPane.showMessageDialog(panel, "Huésped registrado correctamente (AutoServicio).");
            } else {
                JOptionPane.showMessageDialog(panel, "El DNI ya existe en el sistema.");
            }
        });

        // TAB 2: Reserva + Check-in automático
        JPanel tabReservaCheckin = new JPanel(new GridLayout(8, 2, 5, 5));
        JTextField txtDniRes = new JTextField();
        JTextField txtFechaIngRes = new JTextField("2025-01-01");
        JTextField txtFechaSalRes = new JTextField("2025-01-02");
        JComboBox<String> comboHabRes = new JComboBox<>();
        JButton btnCargarHabsRes = new JButton("Actualizar habitaciones");
        JButton btnCrearResYCheckin = new JButton("Reservar + Check-in");
        JLabel lblInfoReserva = new JLabel(" ");

        tabReservaCheckin.add(new JLabel("DNI huésped:"));
        tabReservaCheckin.add(txtDniRes);
        tabReservaCheckin.add(new JLabel("Fecha ingreso (yyyy-MM-dd):"));
        tabReservaCheckin.add(txtFechaIngRes);
        tabReservaCheckin.add(new JLabel("Fecha salida (yyyy-MM-dd):"));
        tabReservaCheckin.add(txtFechaSalRes);
        tabReservaCheckin.add(new JLabel("Habitación:"));
        tabReservaCheckin.add(comboHabRes);
        tabReservaCheckin.add(btnCargarHabsRes);
        tabReservaCheckin.add(btnCrearResYCheckin);
        tabReservaCheckin.add(new JLabel("Estado:"));
        tabReservaCheckin.add(lblInfoReserva);

        btnCargarHabsRes.addActionListener(e -> {
            comboHabRes.removeAllItems();
            for (Habitacion h : hotel.getHabitaciones()) {
                if ("Activado".equalsIgnoreCase(h.getEstadoRegistro())
                        && "Limpia".equalsIgnoreCase(h.getEstado())) {
                    comboHabRes.addItem(h.getNumero() + " - " + h.getTipo());
                }
            }
        });

        btnCrearResYCheckin.addActionListener(e -> {
            String dni = txtDniRes.getText().trim();
            String fi = txtFechaIngRes.getText().trim();
            String fs = txtFechaSalRes.getText().trim();
            String itemHab = (String) comboHabRes.getSelectedItem();
            if (dni.isEmpty() || fi.isEmpty() || fs.isEmpty() || itemHab == null) {
                JOptionPane.showMessageDialog(panel, "Complete todos los campos y seleccione habitación.");
                return;
            }
            int numHab = Integer.parseInt(itemHab.split(" - ")[0]);
            Habitacion hab = null;
            for (Habitacion h : hotel.getHabitaciones()) {
                if (h.getNumero() == numHab) { hab = h; break; }
            }
            if (hab == null) {
                JOptionPane.showMessageDialog(panel, "Habitación no encontrada.");
                return;
            }
            Reserva r = autoServicio.crearReserva(dni, fi, fs, hab);
            if (r == null) {
                lblInfoReserva.setText("No se pudo crear la reserva (DNI no existe).");
                return;
            }
            if (!autoServicio.validarReserva(r)) {
                lblInfoReserva.setText("Reserva inválida.");
                return;
            }
            Estadia eAuto = autoServicio.checkInAutomatico(r);
            if (eAuto == null) {
                lblInfoReserva.setText("No se pudo hacer check-in automático.");
            } else {
                estadiaActualAutoServicio = eAuto;
                lblInfoReserva.setText("Reserva OK, código: " + r.getCodigo());
            }
        });

        // TAB 3: Consumos + Check-out automático (con código + lista servicios)
        JPanel tabConsumoCheckout = new JPanel(new BorderLayout());

        // Parte superior: código + consumo
        JPanel panelDatosAuto = new JPanel(new GridLayout(4, 2, 5, 5));
        JTextField txtCodigoReservaAuto = new JTextField();
        JButton btnCargarPorCodigo = new JButton("Cargar por código");

        JTextField txtServicioCons = new JTextField();
        JTextField txtCantidadCons = new JTextField("1");
        JButton btnRegistrarConsumo = new JButton("Registrar consumo");
        JButton btnCheckoutAuto = new JButton("Check-out automático");
        JLabel lblInfoConsumo = new JLabel(" ");

        panelDatosAuto.add(new JLabel("Código de reserva:"));
        panelDatosAuto.add(txtCodigoReservaAuto);
        panelDatosAuto.add(new JLabel(" "));
        panelDatosAuto.add(btnCargarPorCodigo);

        panelDatosAuto.add(new JLabel("Nombre servicio:"));
        panelDatosAuto.add(txtServicioCons);
        panelDatosAuto.add(new JLabel("Cantidad:"));
        panelDatosAuto.add(txtCantidadCons);

        tabConsumoCheckout.add(panelDatosAuto, BorderLayout.NORTH);

        // Centro: lista de servicios disponibles
        JList<String> listaServiciosAuto = new JList<>(modeloServicios);
        JScrollPane scrollServAuto = new JScrollPane(listaServiciosAuto);
        JButton btnActualizarServiciosAuto = new JButton("Actualizar servicios");
        JPanel panelCentroServ = new JPanel(new BorderLayout());
        panelCentroServ.add(new JLabel("Servicios disponibles:"), BorderLayout.NORTH);
        panelCentroServ.add(scrollServAuto, BorderLayout.CENTER);
        panelCentroServ.add(btnActualizarServiciosAuto, BorderLayout.SOUTH);

        tabConsumoCheckout.add(panelCentroServ, BorderLayout.CENTER);

        // Abajo: acciones y estado
        JPanel panelAbajoAuto = new JPanel(new GridLayout(2, 2, 5, 5));
        panelAbajoAuto.add(btnRegistrarConsumo);
        panelAbajoAuto.add(btnCheckoutAuto);
        panelAbajoAuto.add(new JLabel("Estado:"));
        panelAbajoAuto.add(lblInfoConsumo);

        tabConsumoCheckout.add(panelAbajoAuto, BorderLayout.SOUTH);

        // Lógica autoservicio tab 3
        btnActualizarServiciosAuto.addActionListener(e -> actualizarListaServicios());

        btnCargarPorCodigo.addActionListener(e -> {
            String codStr = txtCodigoReservaAuto.getText().trim();
            if (codStr.isEmpty()) {
                JOptionPane.showMessageDialog(panel, "Ingrese el código de reserva.");
                return;
            }
            try {
                int codigo = Integer.parseInt(codStr);
                Estadia encontrada = autoServicio.buscarEstadiaPorCodigo(codigo);
                if (encontrada == null) {
                    lblInfoConsumo.setText("No se encontró estadía con ese código.");
                } else {
                    estadiaActualAutoServicio = encontrada;
                    lblInfoConsumo.setText("Estadía cargada para código " + codigo);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(panel, "Código inválido.");
            }
        });

        btnRegistrarConsumo.addActionListener(e -> {
            if (estadiaActualAutoServicio == null) {
                JOptionPane.showMessageDialog(panel, "No hay estadía activa cargada.");
                return;
            }
            String nombreServ = txtServicioCons.getText().trim();
            String cantStr = txtCantidadCons.getText().trim();
            if (nombreServ.isEmpty() || cantStr.isEmpty()) {
                JOptionPane.showMessageDialog(panel, "Complete servicio y cantidad.");
                return;
            }
            int cant;
            try {
                cant = Integer.parseInt(cantStr);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(panel, "Cantidad inválida.");
                return;
            }
            Servicio s = null;
            for (Servicio serv : hotel.getServicios()) {
                if (serv.getNombre().equalsIgnoreCase(nombreServ)) {
                    s = serv;
                    break;
                }
            }
            if (s == null) {
                JOptionPane.showMessageDialog(panel, "Servicio no encontrado.");
                return;
            }
            boolean ok = autoServicio.registrarConsumo(estadiaActualAutoServicio, s, cant);
            if (!ok) {
                lblInfoConsumo.setText("No se pudo registrar (servicio desactivado o error).");
            } else {
                lblInfoConsumo.setText("Consumo registrado.");
            }
        });

        btnCheckoutAuto.addActionListener(e -> {
            if (estadiaActualAutoServicio == null) {
                JOptionPane.showMessageDialog(panel, "No hay estadía activa.");
                return;
            }
            double total = autoServicio.checkOutAutomatico(estadiaActualAutoServicio);
            JOptionPane.showMessageDialog(panel, "Check-out realizado. Total: S/ " + total);
            estadiaActualAutoServicio = null;
            lblInfoConsumo.setText("Sin estadía activa.");
        });

        tabs.addTab("Registrar huésped", tabRegHuesped);
        tabs.addTab("Reserva + Check-in", tabReservaCheckin);
        tabs.addTab("Consumos + Check-out", tabConsumoCheckout);

        panel.add(tabs, BorderLayout.CENTER);

        return panel;
    }

   
    // PANEL: Menú Administrador
   
    private JPanel crearPanelMenuAdmin() {
        JPanel panel = new JPanel(new BorderLayout());

        JLabel titulo = new JLabel("Menú Administrador", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        panel.add(titulo, BorderLayout.NORTH);

        JPanel centro = new JPanel(new GridLayout(4, 1, 5, 5));

        JButton btnHabitaciones = new JButton("Gestionar Habitaciones");
        JButton btnEmpleados = new JButton("Ver / Gestionar Empleados");
        JButton btnServicios = new JButton("Ver/Registrar Servicios");
        JButton btnVolver = new JButton("Cerrar sesión / Volver");

        centro.add(btnHabitaciones);
        centro.add(btnEmpleados);
        centro.add(btnServicios);
        centro.add(btnVolver);

        panel.add(centro, BorderLayout.CENTER);

        btnHabitaciones.addActionListener(e -> {
            actualizarListaHabitaciones();
            cardLayout.show(panelPrincipal, "HABITACIONES");
        });

        btnEmpleados.addActionListener(e -> {
            actualizarListaEmpleados();
            cardLayout.show(panelPrincipal, "EMPLEADOS");
        });

        btnServicios.addActionListener(e -> {
            actualizarListaServicios();
            cardLayout.show(panelPrincipal, "SERVICIOS");
        });

        btnVolver.addActionListener(e -> {
            adminActual = null;
            cardLayout.show(panelPrincipal, "ROL");
        });

        return panel;
    }

    
    // PANEL: Menú Empleado
   
    private JPanel crearPanelMenuEmpleado() {
        JPanel panel = new JPanel(new BorderLayout());

        JLabel titulo = new JLabel("Menú Empleado (Recepcionista)", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        panel.add(titulo, BorderLayout.NORTH);

        JPanel centro = new JPanel(new GridLayout(6, 1, 5, 5));

        JButton btnRegHuesped = new JButton("Registrar Huésped");
        JButton btnVerHuespedes = new JButton("Ver Huéspedes");
        JButton btnHabitaciones = new JButton("Ver / Registrar Habitaciones");
        JButton btnReservas = new JButton("Gestionar Reservas");
        JButton btnEstadias = new JButton("Check-in / Check-out");
        JButton btnVolver = new JButton("Cerrar sesión / Volver");

        centro.add(btnRegHuesped);
        centro.add(btnVerHuespedes);
        centro.add(btnHabitaciones);
        centro.add(btnReservas);
        centro.add(btnEstadias);
        centro.add(btnVolver);

        panel.add(centro, BorderLayout.CENTER);

        btnRegHuesped.addActionListener(e -> cardLayout.show(panelPrincipal, "REG_HUESPED"));

        btnVerHuespedes.addActionListener(e -> {
            actualizarListaHuespedes();
            cardLayout.show(panelPrincipal, "LISTA_HUESPEDES");
        });

        btnHabitaciones.addActionListener(e -> {
            actualizarListaHabitaciones();
            cardLayout.show(panelPrincipal, "HABITACIONES");
        });

        btnReservas.addActionListener(e -> {
            actualizarListaReservasEmpleado();
            cardLayout.show(panelPrincipal, "RESERVAS_EMPLEADO");
        });

        btnEstadias.addActionListener(e -> {
            actualizarListaEstadiasEmpleado();
            cardLayout.show(panelPrincipal, "ESTADIAS_EMPLEADO");
        });

        btnVolver.addActionListener(e -> {
            recepActual = null;
            cardLayout.show(panelPrincipal, "ROL");
        });

        return panel;
    }

   
    // PANEL: Empleados (activar/desactivar)
   
    private JPanel crearPanelEmpleados() {
        JPanel panel = new JPanel(new BorderLayout());

        JLabel titulo = new JLabel("Lista de Empleados", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        panel.add(titulo, BorderLayout.NORTH);

        JList<String> lista = new JList<>(modeloEmpleados);
        JScrollPane scroll = new JScrollPane(lista);
        panel.add(scroll, BorderLayout.CENTER);

        JPanel abajo = new JPanel(new GridLayout(1, 3, 5, 5));
        JButton btnActivar = new JButton("Activar");
        JButton btnDesactivar = new JButton("Desactivar");
        JButton btnVolver = new JButton("Volver");
        abajo.add(btnActivar);
        abajo.add(btnDesactivar);
        abajo.add(btnVolver);

        panel.add(abajo, BorderLayout.SOUTH);

        btnVolver.addActionListener(e -> cardLayout.show(panelPrincipal, "MENU_ADMIN"));

        btnActivar.addActionListener(e -> {
            if (adminActual == null) {
                JOptionPane.showMessageDialog(panel, "Debe iniciar sesión como Administrador.");
                return;
            }
            int idx = lista.getSelectedIndex();
            if (idx < 0) {
                JOptionPane.showMessageDialog(panel, "Seleccione un empleado de la lista.");
                return;
            }
            Empleado emp = hotel.getEmpleados().get(idx);
            boolean ok = adminActual.activarEmpleado(emp.getDni());
            if (!ok) JOptionPane.showMessageDialog(panel, "No se pudo activar (ya activado?).");
            actualizarListaEmpleados();
        });

        btnDesactivar.addActionListener(e -> {
            if (adminActual == null) {
                JOptionPane.showMessageDialog(panel, "Debe iniciar sesión como Administrador.");
                return;
            }
            int idx = lista.getSelectedIndex();
            if (idx < 0) {
                JOptionPane.showMessageDialog(panel, "Seleccione un empleado de la lista.");
                return;
            }
            Empleado emp = hotel.getEmpleados().get(idx);
            boolean ok = adminActual.desactivarEmpleado(emp.getDni());
            if (!ok) JOptionPane.showMessageDialog(panel, "No se pudo desactivar (ya desactivado?).");
            actualizarListaEmpleados();
        });

        return panel;
    }

    
    // PANEL: Servicios (activar/desactivar)
    
    private JPanel crearPanelServicios() {
        JPanel panel = new JPanel(new BorderLayout());

        JLabel titulo = new JLabel("Gestión de Servicios", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        panel.add(titulo, BorderLayout.NORTH);

        JPanel formulario = new JPanel(new GridLayout(3, 2, 5, 5));
        JTextField txtNombreServ = new JTextField();
        JTextField txtPrecioServ = new JTextField();
        JButton btnRegistrar = new JButton("Registrar Servicio");
        JButton btnVolver = new JButton("Volver");

        formulario.add(new JLabel("Nombre servicio:"));
        formulario.add(txtNombreServ);
        formulario.add(new JLabel("Precio:"));
        formulario.add(txtPrecioServ);
        formulario.add(btnVolver);
        formulario.add(btnRegistrar);

        panel.add(formulario, BorderLayout.NORTH);

        JList<String> listaServicios = new JList<>(modeloServicios);
        JScrollPane scroll = new JScrollPane(listaServicios);
        panel.add(scroll, BorderLayout.CENTER);

        JPanel abajo = new JPanel(new GridLayout(1, 2, 5, 5));
        JButton btnActivar = new JButton("Activar servicio");
        JButton btnDesactivar = new JButton("Desactivar servicio");
        abajo.add(btnActivar);
        abajo.add(btnDesactivar);

        panel.add(abajo, BorderLayout.SOUTH);

        btnVolver.addActionListener(e -> cardLayout.show(panelPrincipal, "MENU_ADMIN"));

        btnRegistrar.addActionListener(e -> {
            String nombre = txtNombreServ.getText().trim();
            String precioStr = txtPrecioServ.getText().trim();
            if (nombre.isEmpty() || precioStr.isEmpty()) {
                JOptionPane.showMessageDialog(panel, "Complete nombre y precio.");
                return;
            }
            try {
                double precio = Double.parseDouble(precioStr);
                Servicio s = new Servicio(nombre, precio);
                hotel.agregarServicio(s);
                actualizarListaServicios();
                JOptionPane.showMessageDialog(panel, "Servicio registrado.");
                txtNombreServ.setText("");
                txtPrecioServ.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(panel, "Precio inválido.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(panel, "Error al registrar: " + ex.getMessage());
            }
        });

        btnActivar.addActionListener(e -> {
            if (adminActual == null) {
                JOptionPane.showMessageDialog(panel, "Debe iniciar sesión como Administrador.");
                return;
            }
            int idx = listaServicios.getSelectedIndex();
            if (idx < 0) {
                JOptionPane.showMessageDialog(panel, "Seleccione un servicio.");
                return;
            }
            Servicio s = hotel.getServicios().get(idx);
            boolean ok = adminActual.activarServicio(s.getNombre());
            if (!ok) JOptionPane.showMessageDialog(panel, "No se pudo activar (ya activado?).");
            actualizarListaServicios();
        });

        btnDesactivar.addActionListener(e -> {
            if (adminActual == null) {
                JOptionPane.showMessageDialog(panel, "Debe iniciar sesión como Administrador.");
                return;
            }
            int idx = listaServicios.getSelectedIndex();
            if (idx < 0) {
                JOptionPane.showMessageDialog(panel, "Seleccione un servicio.");
                return;
            }
            Servicio s = hotel.getServicios().get(idx);
            boolean ok = adminActual.desactivarServicio(s.getNombre());
            if (!ok) JOptionPane.showMessageDialog(panel, "No se pudo desactivar (ya desactivado?).");
            actualizarListaServicios();
        });

        return panel;
    }

   
    // PANEL: Registrar Huésped
   
    private JPanel crearPanelRegistrarHuesped() {
        JPanel panel = new JPanel(new BorderLayout());

        JLabel titulo = new JLabel("Registrar Huésped", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        panel.add(titulo, BorderLayout.NORTH);

        JPanel centro = new JPanel(new GridLayout(6, 2, 5, 5));

        JTextField txtDni = new JTextField();
        JTextField txtNombre = new JTextField();
        JTextField txtApellido = new JTextField();
        JTextField txtTelefono = new JTextField();
        JButton btnRegistrar = new JButton("Registrar");
        JButton btnVolver = new JButton("Volver");

        centro.add(new JLabel("DNI:"));
        centro.add(txtDni);
        centro.add(new JLabel("Nombre:"));
        centro.add(txtNombre);
        centro.add(new JLabel("Apellido:"));
        centro.add(txtApellido);
        centro.add(new JLabel("Teléfono:"));
        centro.add(txtTelefono);
        centro.add(btnVolver);
        centro.add(btnRegistrar);

        panel.add(centro, BorderLayout.CENTER);

        btnVolver.addActionListener(e -> cardLayout.show(panelPrincipal, "MENU_EMPLEADO"));

        btnRegistrar.addActionListener(e -> {
            if (recepActual == null) {
                JOptionPane.showMessageDialog(panel, "Debe iniciar sesión como empleado.");
                return;
            }
            String dni = txtDni.getText().trim();
            String nombre = txtNombre.getText().trim();
            String apellido = txtApellido.getText().trim();
            String telefono = txtTelefono.getText().trim();

            if (dni.isEmpty() || nombre.isEmpty() || apellido.isEmpty() || telefono.isEmpty()) {
                JOptionPane.showMessageDialog(panel, "Complete todos los campos.");
                return;
            }

            Huesped h = new Huesped(dni, nombre, apellido, telefono);
            recepActual.registrarHuesped(h);
            JOptionPane.showMessageDialog(panel, "Huésped registrado correctamente.");

            txtDni.setText("");
            txtNombre.setText("");
            txtApellido.setText("");
            txtTelefono.setText("");
        });

        return panel;
    }

    
    // PANEL: Lista de Huéspedes
   
    private JPanel crearPanelListaHuespedes() {
        JPanel panel = new JPanel(new BorderLayout());

        JLabel titulo = new JLabel("Lista de Huéspedes", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        panel.add(titulo, BorderLayout.NORTH);

        JList<String> lista = new JList<>(modeloHuespedes);
        JScrollPane scroll = new JScrollPane(lista);
        panel.add(scroll, BorderLayout.CENTER);

        JButton btnVolver = new JButton("Volver");
        panel.add(btnVolver, BorderLayout.SOUTH);

        btnVolver.addActionListener(e -> cardLayout.show(panelPrincipal, "MENU_EMPLEADO"));

        return panel;
    }

    
    // PANEL: Habitaciones
   
    private JPanel crearPanelHabitaciones() {
        JPanel panel = new JPanel(new BorderLayout());

        JLabel titulo = new JLabel("Gestión de Habitaciones", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        panel.add(titulo, BorderLayout.NORTH);

        JPanel formulario = new JPanel(new GridLayout(7, 2, 5, 5));

        JTextField txtNumero = new JTextField();
        JTextField txtCapacidad = new JTextField();
        JTextField txtPrecio = new JTextField();
        String[] tipos = {"Simple", "Doble", "Matrimonial", "Suite"};
        JComboBox<String> comboTipo = new JComboBox<>(tipos);

        JButton btnRegistrar = new JButton("Registrar habitación");
        JButton btnVolverMenu = new JButton("Volver al menú");
        JButton btnLimpiarHab = new JButton("Limpiar (Personal Limpieza)");
        JButton btnModificarHab = new JButton("Modificar habitación seleccionada");
        JButton btnActivarHab = new JButton("Activar habitación");
        JButton btnDesactivarHab = new JButton("Desactivar habitación");

        formulario.add(new JLabel("Número:"));
        formulario.add(txtNumero);
        formulario.add(new JLabel("Capacidad:"));
        formulario.add(txtCapacidad);
        formulario.add(new JLabel("Precio por noche:"));
        formulario.add(txtPrecio);
        formulario.add(new JLabel("Tipo de habitación:"));
        formulario.add(comboTipo);
        formulario.add(btnVolverMenu);
        formulario.add(btnRegistrar);
        formulario.add(btnLimpiarHab);
        formulario.add(btnModificarHab);
        formulario.add(btnActivarHab);
        formulario.add(btnDesactivarHab);

        panel.add(formulario, BorderLayout.NORTH);

        JList<String> listaHabitaciones = new JList<>(modeloHabitaciones);
        JScrollPane scroll = new JScrollPane(listaHabitaciones);
        panel.add(scroll, BorderLayout.CENTER);

        btnVolverMenu.addActionListener(e -> {
            if (adminActual != null) {
                cardLayout.show(panelPrincipal, "MENU_ADMIN");
            } else if (recepActual != null) {
                cardLayout.show(panelPrincipal, "MENU_EMPLEADO");
            } else {
                cardLayout.show(panelPrincipal, "ROL");
            }
        });

        btnRegistrar.addActionListener(e -> {
            try {
                int numero = Integer.parseInt(txtNumero.getText().trim());
                int capacidad = Integer.parseInt(txtCapacidad.getText().trim());
                double precio = Double.parseDouble(txtPrecio.getText().trim());
                String tipo = (String) comboTipo.getSelectedItem();

                Habitacion hab = new Habitacion(numero, capacidad, precio, tipo);
                hotel.agregarHabitacion(hab);
                actualizarListaHabitaciones();

                JOptionPane.showMessageDialog(panel, "Habitación registrada correctamente.");

                txtNumero.setText("");
                txtCapacidad.setText("");
                txtPrecio.setText("");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(panel, "Número, capacidad y precio deben ser numéricos.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(panel, "Error al registrar habitación: " + ex.getMessage());
            }
        });

        btnLimpiarHab.addActionListener(e -> {
            int idx = listaHabitaciones.getSelectedIndex();
            if (idx < 0) {
                JOptionPane.showMessageDialog(panel, "Seleccione una habitación de la lista.");
                return;
            }
            Habitacion habSeleccionada = hotel.getHabitaciones().get(idx);
            if (recepActual != null) {
                recepActual.limpiarHabitacion(habSeleccionada);
                actualizarListaHabitaciones();
                JOptionPane.showMessageDialog(panel, "Habitación limpiada (Personal de limpieza).");
            } else {
                JOptionPane.showMessageDialog(panel, "Solo el recepcionista puede solicitar limpieza.");
            }
        });

        btnModificarHab.addActionListener(e -> {
            if (adminActual == null) {
                JOptionPane.showMessageDialog(panel, "Debe iniciar sesión como Administrador.");
                return;
            }
            int idx = listaHabitaciones.getSelectedIndex();
            if (idx < 0) {
                JOptionPane.showMessageDialog(panel, "Seleccione una habitación a modificar.");
                return;
            }
            Habitacion habSeleccionada = hotel.getHabitaciones().get(idx);
            try {
                int nuevaCap = Integer.parseInt(txtCapacidad.getText().trim());
                double nuevoPrecio = Double.parseDouble(txtPrecio.getText().trim());
                String nuevoTipo = (String) comboTipo.getSelectedItem();

                boolean ok = adminActual.modificarHabitacion(habSeleccionada.getNumero(),
                                                             nuevaCap, nuevoPrecio, nuevoTipo);
                if (ok) {
                    actualizarListaHabitaciones();
                    JOptionPane.showMessageDialog(panel, "Habitación modificada correctamente.");
                } else {
                    JOptionPane.showMessageDialog(panel, "No se pudo modificar la habitación.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(panel, "Capacidad y precio deben ser numéricos.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(panel, "Error al modificar: " + ex.getMessage());
            }
        });

        btnActivarHab.addActionListener(e -> {
            if (adminActual == null) {
                JOptionPane.showMessageDialog(panel, "Debe iniciar sesión como Administrador.");
                return;
            }
            int idx = listaHabitaciones.getSelectedIndex();
            if (idx < 0) {
                JOptionPane.showMessageDialog(panel, "Seleccione una habitación.");
                return;
            }
            Habitacion hab = hotel.getHabitaciones().get(idx);
            boolean ok = adminActual.activarHabitacion(hab.getNumero());
            if (!ok) JOptionPane.showMessageDialog(panel, "No se pudo activar (ya activada?).");
            actualizarListaHabitaciones();
        });

        btnDesactivarHab.addActionListener(e -> {
            if (adminActual == null) {
                JOptionPane.showMessageDialog(panel, "Debe iniciar sesión como Administrador.");
                return;
            }
            int idx = listaHabitaciones.getSelectedIndex();
            if (idx < 0) {
                JOptionPane.showMessageDialog(panel, "Seleccione una habitación.");
                return;
            }
            Habitacion hab = hotel.getHabitaciones().get(idx);
            boolean ok = adminActual.desactivarHabitacion(hab.getNumero());
            if (!ok) JOptionPane.showMessageDialog(panel, "No se pudo desactivar (ya desactivada?).");
            actualizarListaHabitaciones();
        });

        return panel;
    }

   
    // PANEL: Reservas (Recepcionista)
   
    private JPanel crearPanelReservasEmpleado() {
        JPanel panel = new JPanel(new BorderLayout());

        JLabel titulo = new JLabel("Reservas (Recepcionista)", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        panel.add(titulo, BorderLayout.NORTH);

        JPanel zonaAlta = new JPanel(new GridLayout(6, 2, 5, 5));

        JComboBox<String> comboHuesped = new JComboBox<>();
        JComboBox<String> comboHabitacion = new JComboBox<>();
        JTextField txtFi = new JTextField("2025-01-01");
        JTextField txtFs = new JTextField("2025-01-02");
        JButton btnActualizarListas = new JButton("Actualizar listas");
        JButton btnCrearReserva = new JButton("Crear reserva");

        zonaAlta.add(new JLabel("Huésped:"));
        zonaAlta.add(comboHuesped);
        zonaAlta.add(new JLabel("Habitación:"));
        zonaAlta.add(comboHabitacion);
        zonaAlta.add(new JLabel("Fecha ingreso (yyyy-MM-dd):"));
        zonaAlta.add(txtFi);
        zonaAlta.add(new JLabel("Fecha salida (yyyy-MM-dd):"));
        zonaAlta.add(txtFs);
        zonaAlta.add(btnActualizarListas);
        zonaAlta.add(btnCrearReserva);

        panel.add(zonaAlta, BorderLayout.NORTH);

        JPanel zonaBaja = new JPanel(new BorderLayout());
        JList<String> listaReservas = new JList<>(modeloReservasEmpleado);
        JScrollPane scroll = new JScrollPane(listaReservas);
        zonaBaja.add(scroll, BorderLayout.CENTER);

        JPanel acciones = new JPanel(new GridLayout(2, 2, 5, 5));
        JComboBox<String> comboHabNueva = new JComboBox<>();
        JButton btnActualizarHabsNueva = new JButton("Actualizar hab. nueva");
        JButton btnModificarHabReserva = new JButton("Cambiar habitación reserva");
        JButton btnVolver = new JButton("Volver");

        acciones.add(new JLabel("Nueva habitación:"));
        acciones.add(comboHabNueva);
        acciones.add(btnActualizarHabsNueva);
        acciones.add(btnModificarHabReserva);
        acciones.add(btnVolver);

        zonaBaja.add(acciones, BorderLayout.SOUTH);

        panel.add(zonaBaja, BorderLayout.CENTER);

        btnActualizarListas.addActionListener(e -> {
            comboHuesped.removeAllItems();
            for (Huesped h : hotel.getHuespedes()) {
                comboHuesped.addItem(h.getDni() + " - " + h.getNombre());
            }
            comboHabitacion.removeAllItems();
            for (Habitacion h : hotel.getHabitaciones()) {
                if ("Activado".equalsIgnoreCase(h.getEstadoRegistro())
                        && "Limpia".equalsIgnoreCase(h.getEstado())) {
                    comboHabitacion.addItem(h.getNumero() + " - " + h.getTipo());
                }
            }
        });

        btnCrearReserva.addActionListener(e -> {
            if (recepActual == null) {
                JOptionPane.showMessageDialog(panel, "Debe iniciar sesión como recepcionista.");
                return;
            }
            String itemHuesped = (String) comboHuesped.getSelectedItem();
            String itemHab = (String) comboHabitacion.getSelectedItem();
            String fi = txtFi.getText().trim();
            String fs = txtFs.getText().trim();
            if (itemHuesped == null || itemHab == null || fi.isEmpty() || fs.isEmpty()) {
                JOptionPane.showMessageDialog(panel, "Complete todos los campos y listas.");
                return;
            }
            String dni = itemHuesped.split(" - ")[0];
            Huesped huesped = null;
            for (Huesped h : hotel.getHuespedes()) {
                if (h.getDni().equals(dni)) { huesped = h; break; }
            }
            int numHab = Integer.parseInt(itemHab.split(" - ")[0]);
            Habitacion hab = null;
            for (Habitacion h : hotel.getHabitaciones()) {
                if (h.getNumero() == numHab) { hab = h; break; }
            }
            if (huesped == null || hab == null) {
                JOptionPane.showMessageDialog(panel, "Huésped o habitación no encontrados.");
                return;
            }
            Reserva r = recepActual.crearReserva(huesped, fi, fs, hab);
            JOptionPane.showMessageDialog(panel, "Reserva creada, código: " + r.getCodigo());
            actualizarListaReservasEmpleado();
        });

        btnActualizarHabsNueva.addActionListener(e -> {
            comboHabNueva.removeAllItems();
            for (Habitacion h : hotel.getHabitaciones()) {
                if ("Activado".equalsIgnoreCase(h.getEstadoRegistro())
                        && "Limpia".equalsIgnoreCase(h.getEstado())) {
                    comboHabNueva.addItem(h.getNumero() + " - " + h.getTipo());
                }
            }
        });

        btnModificarHabReserva.addActionListener(e -> {
            int idx = listaReservas.getSelectedIndex();
            if (idx < 0) {
                JOptionPane.showMessageDialog(panel, "Seleccione una reserva de la lista.");
                return;
            }
            String itemHab = (String) comboHabNueva.getSelectedItem();
            if (itemHab == null) {
                JOptionPane.showMessageDialog(panel, "Seleccione una nueva habitación.");
                return;
            }
            int numHabNuevo = Integer.parseInt(itemHab.split(" - ")[0]);
            Habitacion habNueva = null;
            for (Habitacion h : hotel.getHabitaciones()) {
                if (h.getNumero() == numHabNuevo) { habNueva = h; break; }
            }
            if (habNueva == null) {
                JOptionPane.showMessageDialog(panel, "Habitación nueva no encontrada.");
                return;
            }
            Reserva reservaSel = reservasEmpleadoCache.get(idx);
            recepActual.modificarReservaHabitacion(reservaSel, habNueva);
            JOptionPane.showMessageDialog(panel, "Habitación de la reserva actualizada.");
            actualizarListaReservasEmpleado();
        });

        btnVolver.addActionListener(e -> cardLayout.show(panelPrincipal, "MENU_EMPLEADO"));

        return panel;
    }

    
    // PANEL: Estadías (Check-in / Check-out + agregar servicios)
    
    private JPanel crearPanelEstadiasEmpleado() {
        JPanel panel = new JPanel(new BorderLayout());

        JLabel titulo = new JLabel("Check-in / Check-out (Recepcionista)", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        panel.add(titulo, BorderLayout.NORTH);

        JPanel centro = new JPanel(new GridLayout(1, 2, 5, 5));

        // Reservas para check-in
        JPanel panelReservas = new JPanel(new BorderLayout());
        JLabel lblRes = new JLabel("Reservas disponibles:");
        JList<String> listaRes = new JList<>(modeloReservasEmpleado);
        JButton btnRefrescarRes = new JButton("Refrescar reservas");
        JButton btnCheckIn = new JButton("Check-in");

        panelReservas.add(lblRes, BorderLayout.NORTH);
        panelReservas.add(new JScrollPane(listaRes), BorderLayout.CENTER);

        JPanel surRes = new JPanel(new GridLayout(1, 2, 5, 5));
        surRes.add(btnRefrescarRes);
        surRes.add(btnCheckIn);
        panelReservas.add(surRes, BorderLayout.SOUTH);

        // Estadías para check-out + agregar servicios
        JPanel panelEstadias = new JPanel(new BorderLayout());
        JLabel lblEst = new JLabel("Estadías activas:");
        JList<String> listaEst = new JList<>(modeloEstadiasEmpleado);
        JButton btnRefrescarEst = new JButton("Refrescar estadías");
        JButton btnCheckOut = new JButton("Check-out");
        JButton btnVolver = new JButton("Volver");

        panelEstadias.add(lblEst, BorderLayout.NORTH);
        panelEstadias.add(new JScrollPane(listaEst), BorderLayout.CENTER);

        // Panel de botones + agregar servicio
        JPanel surEst = new JPanel(new BorderLayout());

        JPanel panelBotonesEst = new JPanel(new GridLayout(1, 3, 5, 5));
        panelBotonesEst.add(btnRefrescarEst);
        panelBotonesEst.add(btnCheckOut);
        panelBotonesEst.add(btnVolver);

        JPanel panelConsumoEst = new JPanel(new GridLayout(2, 2, 5, 5));
        JTextField txtServEst = new JTextField();
        JTextField txtCantEst = new JTextField("1");
        JButton btnAgregarServEst = new JButton("Agregar servicio a estadía");

        panelConsumoEst.add(new JLabel("Servicio:"));
        panelConsumoEst.add(txtServEst);
        panelConsumoEst.add(new JLabel("Cantidad:"));
        panelConsumoEst.add(txtCantEst);

        surEst.add(panelBotonesEst, BorderLayout.NORTH);
        surEst.add(btnAgregarServEst, BorderLayout.CENTER);
        surEst.add(panelConsumoEst, BorderLayout.SOUTH);

        panelEstadias.add(surEst, BorderLayout.SOUTH);

        centro.add(panelReservas);
        centro.add(panelEstadias);

        panel.add(centro, BorderLayout.CENTER);

        btnRefrescarRes.addActionListener(e -> actualizarListaReservasEmpleado());
        btnRefrescarEst.addActionListener(e -> actualizarListaEstadiasEmpleado());

        btnCheckIn.addActionListener(e -> {
            if (recepActual == null) {
                JOptionPane.showMessageDialog(panel, "Debe iniciar sesión como recepcionista.");
                return;
            }
            int idx = listaRes.getSelectedIndex();
            if (idx < 0) {
                JOptionPane.showMessageDialog(panel, "Seleccione una reserva.");
                return;
            }
            Reserva reservaSel = reservasEmpleadoCache.get(idx);
            Estadia est = recepActual.checkIn(reservaSel);
            JOptionPane.showMessageDialog(panel, "Check-in realizado. Habitación " + est.getHabitacion().getNumero());
            actualizarListaEstadiasEmpleado();
            actualizarListaReservasEmpleado();  // ya no pendiente
            actualizarListaHabitaciones();
        });

        btnCheckOut.addActionListener(e -> {
            if (recepActual == null) {
                JOptionPane.showMessageDialog(panel, "Debe iniciar sesión como recepcionista.");
                return;
            }
            int idx = listaEst.getSelectedIndex();
            if (idx < 0) {
                JOptionPane.showMessageDialog(panel, "Seleccione una estadía.");
                return;
            }
            Estadia estSel = estadiasEmpleadoCache.get(idx);
            double total = recepActual.checkOut(estSel);
            JOptionPane.showMessageDialog(panel, "Check-out realizado. Total: S/ " + total);
            actualizarListaEstadiasEmpleado();
            actualizarListaHabitaciones();
        });

        btnVolver.addActionListener(e -> cardLayout.show(panelPrincipal, "MENU_EMPLEADO"));

        // 👉 Agregar servicio a estadía
        btnAgregarServEst.addActionListener(e -> {
            if (recepActual == null) {
                JOptionPane.showMessageDialog(panel, "Debe iniciar sesión como recepcionista.");
                return;
            }
            int idx = listaEst.getSelectedIndex();
            if (idx < 0) {
                JOptionPane.showMessageDialog(panel, "Seleccione una estadía.");
                return;
            }
            Estadia estSel = estadiasEmpleadoCache.get(idx);

            String nombreServ = txtServEst.getText().trim();
            String cantStr = txtCantEst.getText().trim();
            if (nombreServ.isEmpty() || cantStr.isEmpty()) {
                JOptionPane.showMessageDialog(panel, "Complete servicio y cantidad.");
                return;
            }
            int cant;
            try {
                cant = Integer.parseInt(cantStr);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(panel, "Cantidad inválida.");
                return;
            }
            Servicio servEncontrado = null;
            for (Servicio s : hotel.getServicios()) {
                if (s.getNombre().equalsIgnoreCase(nombreServ)) {
                    servEncontrado = s;
                    break;
                }
            }
            if (servEncontrado == null) {
                JOptionPane.showMessageDialog(panel, "Servicio no encontrado.");
                return;
            }
            try {
                recepActual.registrarConsumo(estSel, servEncontrado, cant);
                JOptionPane.showMessageDialog(panel, "Servicio agregado a la estadía.");
                actualizarListaEstadiasEmpleado();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(panel, "No se pudo agregar: " + ex.getMessage());
            }
        });

        return panel;
    }

   
    // Helpers listas
  
    private void actualizarListaHabitaciones() {
        modeloHabitaciones.clear();
        for (Habitacion h : hotel.getHabitaciones()) {
            modeloHabitaciones.addElement(h.toString());
        }
    }

    private void actualizarListaEmpleados() {
        modeloEmpleados.clear();
        for (Empleado e : hotel.getEmpleados()) {
            String rol;
            if (e instanceof Administrador) rol = "Administrador";
            else if (e instanceof Recepcionista) rol = "Recepcionista";
            else if (e instanceof PersonalLimpieza) rol = "Personal Limpieza";
            else rol = "Empleado";

            modeloEmpleados.addElement(e.getDni() + " - " + e.getNombre() + " " +
                    e.getApellido() + " (" + rol + ", " + e.getEstado() + ")");
        }
    }

    private void actualizarListaHuespedes() {
        modeloHuespedes.clear();
        for (Huesped h : hotel.getHuespedes()) {
            modeloHuespedes.addElement(h.getDni() + " - " + h.getNombre() + " " +
                    h.getApellido() + " | Tel: " + h.getTelefono());
        }
    }

    private void actualizarListaServicios() {
        modeloServicios.clear();
        for (Servicio s : hotel.getServicios()) {
            modeloServicios.addElement(s.toString());
        }
    }

    private void actualizarListaReservasEmpleado() {
        modeloReservasEmpleado.clear();
        reservasEmpleadoCache = new ArrayList<>(hotel.getReservas());
        for (Reserva r : reservasEmpleadoCache) {
            modeloReservasEmpleado.addElement(r.toString());
        }
    }

    private void actualizarListaEstadiasEmpleado() {
        modeloEstadiasEmpleado.clear();
        estadiasEmpleadoCache = new ArrayList<>(hotel.getEstadias());
        for (Estadia e : estadiasEmpleadoCache) {
            modeloEstadiasEmpleado.addElement(
                    "Huésped " + e.getHuesped().getDni() +
                    " | Hab " + e.getHabitacion().getNumero() +
                    " | Total (hasta ahora): S/ " + e.calcularTotal()
            );
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new HotelGUI().setVisible(true));
    }
}
