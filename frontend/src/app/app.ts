import { Component, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { SkillmatchService, Student } from './services/skillmatch';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './app.html',
  styleUrl: './app.scss'
})
export class App {
  student: Student = { name: '', email: '', gpa: 0, workAuthStatus: 'citizen', skills: [] };
  skillsInput = '';
  matches = signal<any[]>([]);
  loading = signal(false);
  submitted = signal(false);

  constructor(private api: SkillmatchService) {}

  ngOnInit() {
    this.api.syncJobs().subscribe(() => console.log('jobs synced'));
  }

  onSubmit() {
    this.loading.set(true);
    this.student.skills = this.skillsInput.split(',').map(s => s.trim()).filter(s => s);
    this.api.createStudent(this.student).subscribe(saved => {
      this.api.getMatches(saved.id!).subscribe(results => {
        this.matches.set(results);
        this.loading.set(false);
        this.submitted.set(true);
      });
    });
  }
}