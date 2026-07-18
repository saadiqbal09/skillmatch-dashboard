import { TestBed } from '@angular/core/testing';

import { Skillmatch } from './skillmatch';

describe('Skillmatch', () => {
  let service: Skillmatch;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(Skillmatch);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
