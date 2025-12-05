create database if not exists plataforma_lengua;
use plataforma_lengua;

create table if not exists Categoria (
  id int auto_increment primary KEY,
  nombre varchar(100) not null unique
);

create table if not exists Curso (
  id int auto_increment primary key,
  titulo varchar(150) not null,
  descripcion text,
  categoria_id int not null,
  foreign key (categoria_id) references categoria(id)
);

create table if not exists Estudiante (
  id int auto_increment primary key,
  nombre varchar(150) not null,
  email varchar(150) not null unique
);

create table if not exists estudiantes_cursos (
  estudiante_id int not null,
  curso_id int not null,
  primary key(estudiante_id, curso_id),
  foreign key(estudiante_id) references estudiante(id) on delete cascade,
  foreign key(curso_id) references curso(id) on delete cascade
);