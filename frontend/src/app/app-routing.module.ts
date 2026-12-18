import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';

import { HomeComponent } from './pages/home/home.component';
import { AuthComponent } from './pages/auth/auth.component';
import { RegisterComponent } from './pages/register/register.component';
import { MythDetailsComponent } from './pages/myth-details/myth-details.component';
import { SearchComponent } from './pages/search/search.component';
import { ContributorComponent } from './pages/contributor/contributor.component';
import { ContributorSubmissionsComponent } from './pages/contributor-submissions/contributor-submissions.component';
import { AdminComponent } from './pages/admin/admin.component';

const routes: Routes = [
  { path: '', component: HomeComponent },
  { path: 'home', component: HomeComponent },
  { path: 'login', component: AuthComponent },
  { path: 'register', component: RegisterComponent },
  { path: 'myths/:id', component: MythDetailsComponent },
  { path: 'search', component: SearchComponent },
  { path: 'contributor', component: ContributorComponent },
  { path: 'contributor/submissions', component: ContributorSubmissionsComponent },
  { path: 'admin', component: AdminComponent }
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }



