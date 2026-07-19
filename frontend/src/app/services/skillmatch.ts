import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

const API = 'http://54.242.160.207:8081/api';

export interface Student {
  id?: number;
  name: string;
  email: string;
  gpa: number;
  workAuthStatus: string;
  preferredLocation: string;
  resumeFileName?: string;
  skills: string[];
}

@Injectable({ providedIn: 'root' })
export class SkillmatchService {
  constructor(private http: HttpClient) {}

  createStudent(student: Student): Observable<Student> {
    return this.http.post<Student>(`${API}/students`, student);
  }

  getMatches(studentId: number): Observable<any[]> {
    return this.http.get<any[]>(`${API}/students/${studentId}/matches`);
  }

  syncJobs(): Observable<any> {
    return this.http.post(`${API}/sync-jobs`, {});
  }
}
