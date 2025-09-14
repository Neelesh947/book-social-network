import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { Main } from './pages/main/main';
import { BookList } from './pages/book-list/book-list';
import { MyBooks } from './pages/my-books/my-books';
import { ManageBook } from './pages/manage-book/manage-book';
import { BorrowedBookList } from './pages/borrowed-book-list/borrowed-book-list';
import { ReturnedBook } from './pages/returned-book/returned-book';
import { authGuard } from '../../services/guards/auth-guard';

const routes: Routes = [
  {
    path: '',
    component: Main,
    children: [
      {
        path: '',
        component: BookList,
        canActivate: [authGuard]
      },
      {
        path:'my-books',
        component: MyBooks,
        canActivate: [authGuard]
      },
      {
        path:'manage',
        component: ManageBook,
        canActivate: [authGuard]
      },
      {
        path:'my-borrowed-books',
        component:BorrowedBookList,
        canActivate: [authGuard]
      },
      {
        path:'my-returned-books',
        component:ReturnedBook,
        canActivate: [authGuard]
      }
    ]
  }
];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})
export class BookRoutingModule { }
