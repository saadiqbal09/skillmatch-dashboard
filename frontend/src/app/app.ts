import { Component, signal, computed } from '@angular/core';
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
  student: Student = { name: '', email: '', gpa: 0, workAuthStatus: 'citizen', preferredLocation: '', skills: [] };
  skillsInput = '';
  resumeFileName = signal<string | null>(null);
  matches = signal<any[]>([]);
  loading = signal(false);
  submitted = signal(false);

  // filters
  filterRole = signal('');
  filterLocation = signal('');
  filterMode = signal('');
  filterSponsorship = signal('');

  filteredMatches = computed(() => {
    return this.matches().filter(m => {
      const l = m.listing;
      const roleOk = !this.filterRole() || l.title.toLowerCase().includes(this.filterRole().toLowerCase());
      const locOk = !this.filterLocation() || l.location.toLowerCase().includes(this.filterLocation().toLowerCase());
      const modeOk = !this.filterMode() || l.workMode === this.filterMode();
      const sponsorOk = !this.filterSponsorship() ||
        (this.filterSponsorship() === 'yes' && l.visaSponsorshipRequired) ||
        (this.filterSponsorship() === 'no' && !l.visaSponsorshipRequired);
      return roleOk && locOk && modeOk && sponsorOk;
    });
  });

  constructor(private api: SkillmatchService) {}

  ngOnInit() {
    this.api.syncJobs().subscribe(() => console.log('jobs synced'));
  }

  onResumeSelected(event: Event) {
    const input = event.target as HTMLInputElement;
    if (input.files && input.files[0]) {
      this.resumeFileName.set(input.files[0].name);
    }
  }

  onSubmit() {
    if (!this.student.name.trim() || !this.student.email.trim() || this.student.gpa < 1 || !this.skillsInput.trim() || !this.student.preferredLocation.trim()) {
      alert('Please fill in your name, email, GPA, preferred location, and at least one skill.');
      return;
    }
    this.loading.set(true);
    this.student.skills = this.skillsInput.split(',').map(s => s.trim()).filter(s => s);
    this.student.resumeFileName = this.resumeFileName() || undefined;
    this.api.createStudent(this.student).subscribe(saved => {
      this.api.getMatches(saved.id!).subscribe(results => {
        this.matches.set(results);
        this.loading.set(false);
        this.submitted.set(true);
      });
    });
  }
}
