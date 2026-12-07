function mostrarImagen(input) {

    if (input.files && input.files[0]) {

        const imagen = input.files[0];
        const maximo = 512 * 1024;

        if (imagen.size <= maximo) {

            const lector = new FileReader();

            lector.onload = function (e) {

                const preview = document.getElementById('blah');

                if (preview) {
                    preview.src = e.target.result;
                    preview.height = 200;
                }
            };

            lector.readAsDataURL(imagen);

        } else {

            alert("La imagen seleccionada es muy grande... no debe superar los 512 Kb!");
            input.value = "";

        }
    }
}

let idCategoriaSeleccionada = null;
let idProductoSeleccionado = null;

document.addEventListener('DOMContentLoaded', function () {

    const confirmModal = document.getElementById('confirmModal');

    if (confirmModal) {

        confirmModal.addEventListener('show.bs.modal', function (event) {

            const button = event.relatedTarget;

            idCategoriaSeleccionada = button.getAttribute('data-id');

            const descripcion = button.getAttribute('data-descripcion');

            document.getElementById('modalDescripcion').textContent =
                    descripcion;

            console.log(
                    "Categoría seleccionada:",
                    idCategoriaSeleccionada
            );
        });
    }

    const confirmModalProducto =
            document.getElementById('confirmModalProducto');

    if (confirmModalProducto) {

        confirmModalProducto.addEventListener(
                'show.bs.modal',
                function (event) {

                    const button = event.relatedTarget;

                    idProductoSeleccionado =
                            button.getAttribute('data-id');

                    const descripcion =
                            button.getAttribute('data-descripcion');

                    document.getElementById(
                            'modalDescripcionProducto'
                    ).textContent = descripcion;

                    console.log(
                            "Producto seleccionado:",
                            idProductoSeleccionado
                    );
                }
        );
    }

    setTimeout(() => {

        document.querySelectorAll('.toast').forEach(t => {
            t.classList.remove('show');
        });

    }, 5000);
});

function confirmarEliminacion() {

    const formulario =
            document.getElementById('formEliminarCategoria');

    if (idCategoriaSeleccionada !== null && formulario) {

        formulario.action =
                '/categoria/eliminar/' +
                encodeURIComponent(idCategoriaSeleccionada);

        formulario.submit();

    } else {

        alert("No se pudo obtener el ID o el formulario de la categoría.");

    }
}

function confirmarEliminacionProducto() {

    const formulario =
            document.getElementById('formEliminarProducto');

    if (idProductoSeleccionado !== null && formulario) {

        formulario.action =
                '/producto/eliminar/' +
                encodeURIComponent(idProductoSeleccionado);

        formulario.submit();

    } else {

        alert("No se pudo obtener el ID o el formulario del producto.");

    }
}