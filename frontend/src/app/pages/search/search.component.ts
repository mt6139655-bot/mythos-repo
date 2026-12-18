
import { Component } from '@angular/core';

@Component({
  selector: 'app-search',
  templateUrl: './search.component.html',
  styleUrls: ['./search.component.css']
})
export class SearchComponent {

  searchTerm = '';
  selectedCategory = 'All';

  categories = [
    'All',
    'Greek',
    'Egyptian',
    'Norse',
    'Japanese'
  ];

  myths = [
    {
      id: 1,
      title: 'The Legend of Anubis',
      civilization: 'Egyptian',
      description: 'The ancient guardian of the dead and the guide of souls through the afterlife.',
      image: 'https://images.unsplash.com/photo-1568322445389-f64ac2515020?w=800',
      tag: 'Afterlife'
    },
    {
      id: 2,
      title: 'The Fall of Icarus',
      civilization: 'Greek',
      description: 'A tragic tale of ambition, freedom, and the danger of flying too close to the sun.',
      image: 'https://images.unsplash.com/photo-1462331940025-496dfbfc7564',
      tag: 'Tragedy'
    },
    {
      id: 3,
      title: 'The World Tree',
      civilization: 'Norse',
      description: 'Yggdrasil, the sacred tree connecting the nine worlds of Norse mythology.',
      image: 'https://images.unsplash.com/photo-1511497584788-876760111969',
      tag: 'Cosmos'
    },
    {
      id: 4,
      title: 'The Tale of Amaterasu',
      civilization: 'Japanese',
      description: 'The sun goddess whose light brought life and balance to the world.',
      image: 'https://images.unsplash.com/photo-1493976040374-85c8e12f0c0e',
      tag: 'Deities'
    },
    {
      id: 5,
      title: 'The Labyrinth of Minos',
      civilization: 'Greek',
      description: 'A mysterious maze built to contain the legendary Minotaur.',
      image: 'https://images.unsplash.com/photo-1518709268805-4e9042af9f23',
      tag: 'Mystery'
    },
    {
      id: 6,
      title: 'The Book of Thoth',
      civilization: 'Egyptian',
      description: 'An ancient tale about forbidden knowledge and the power of divine wisdom.',
      image: 'https://images.unsplash.com/photo-1512820790803-83ca734da794',
      tag: 'Magic'
    }
  ];

  get filteredMyths() {
    return this.myths.filter(myth => {

      const matchesCategory =
        this.selectedCategory === 'All' ||
        myth.civilization === this.selectedCategory;

      const matchesSearch =
        myth.title.toLowerCase().includes(this.searchTerm.toLowerCase()) ||
        myth.civilization.toLowerCase().includes(this.searchTerm.toLowerCase()) ||
        myth.tag.toLowerCase().includes(this.searchTerm.toLowerCase());

      return matchesCategory && matchesSearch;
    });
  }

  selectCategory(category: string) {
    this.selectedCategory = category;
  }

}

