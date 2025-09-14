import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ReturnedBook } from './returned-book';

describe('ReturnedBook', () => {
  let component: ReturnedBook;
  let fixture: ComponentFixture<ReturnedBook>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ReturnedBook]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ReturnedBook);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
