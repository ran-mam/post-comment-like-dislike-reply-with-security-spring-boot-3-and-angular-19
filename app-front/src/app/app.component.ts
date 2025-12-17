import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { Header } from "./features/layout/header/header";

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, Header],
  templateUrl: './app.component.html',
  styleUrl: './app.component.scss'
})
export class AppComponent {
  title = 'whatsapp-clone-ui';
}
