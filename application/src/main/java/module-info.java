module catpoint.application {
    requires java.desktop;
    requires catpoint.service;
    requires catpoint.data;
    requires catpoint.image;

    requires com.miglayout.swing;

    exports com.udacity.catpoint.application;
}
