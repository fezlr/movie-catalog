const modal = new bootstrap.Modal(document.getElementById('movieModal'));

function openCreateModal() {
    document.getElementById('movieId').value = '';
    document.getElementById('movieTitle').value = '';
    document.getElementById('movieDescription').value = '';
    document.getElementById('movieReleaseDate').value = '';
    document.getElementById('movieDuration').value = '';
    document.getElementById('movieGenre').value = '';
    document.getElementById('movieDirector').value = '';

    modal.show();
}

function openEditModal(btn) {
    document.getElementById('movieId').value = btn.dataset.id || '';
    document.getElementById('movieTitle').value = btn.dataset.title || '';
    document.getElementById('movieDescription').value = btn.dataset.description || '';
    document.getElementById('movieReleaseDate').value = btn.dataset.releaseDate || '';
    document.getElementById('movieDuration').value = btn.dataset.duration || '';
    document.getElementById('movieGenre').value = btn.dataset.genre || '';
    document.getElementById('movieDirector').value = btn.dataset.director || '';

    modal.show();
}

function getValue(id) {
    const el = document.getElementById(id);
    return el && el.value !== '' ? el.value : null;
}

async function saveMovie() {
    const id = document.getElementById('movieId').value;

    const isEdit = id !== '';

    if (isEdit) {
        const data = {
            id: Number(id),
            title: getValue('movieTitle'),
            description: getValue('movieDescription'),
            releaseDate: getValue('movieReleaseDate'),
            duration: getValue('movieDuration')
                ? Number(getValue('movieDuration'))
                : null,
            genre: getValue('movieGenre'),
            director: getValue('movieDirector')
        };

        const res = await fetch('/api/v1/movie/update', {
            method: 'PATCH',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(data)
        });

        if (res.ok) {
            location.reload();
        } else {
            alert('Error');
        }

        return;
    }

    const data = {
        id: null,
        title: getValue('movieTitle'),
        description: getValue('movieDescription'),
        releaseDate: getValue('movieReleaseDate'),
        duration: getValue('movieDuration')
            ? Number(getValue('movieDuration'))
            : null,
        genre: getValue('movieGenre'),
        director: getValue('movieDirector')
    };

    const res = await fetch('/api/v1/movie/create', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(data)
    });

    if (res.ok) {
        location.reload();
    } else {
        alert('Error');
    }
}

async function deleteMovie(btn) {
    if (!confirm('Delete movie?')) {
        return;
    }

    const id = btn.dataset.id
        ? Number(btn.dataset.id)
        : null;

    const res = await fetch('/api/v1/movie/delete', {
        method: 'DELETE',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify({ id })
    });

    if (res.ok) {
        location.reload();
    } else {
        alert('Error');
    }
}