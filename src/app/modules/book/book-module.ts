import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';

import { BookRoutingModule } from './book-routing-module';
import { Main } from './pages/main/main';
import { Menu } from './component/menu/menu';
import { BookList } from './pages/book-list/book-list';
import { BookCard } from './component/book-card/book-card';
import { Rating } from './component/rating/rating';
import { MyBooks } from './pages/my-books/my-books';
import { ManageBook } from './pages/manage-book/manage-book';
import { FormsModule } from '@angular/forms';
import { BorrowedBookList } from './pages/borrowed-book-list/borrowed-book-list';
import { ReturnedBook } from './pages/returned-book/returned-book';
import { BookDetails } from './pages/book-details/book-details';


@NgModule({
  declarations: [
    Main,
    Menu,
    BookList,
    BookCard,
    Rating,
    MyBooks,
    ManageBook,
    BorrowedBookList,
    ReturnedBook,
    BookDetails
  ],
  imports: [
    CommonModule,
    BookRoutingModule,
    FormsModule
  ]
})
export class BookModule { }
