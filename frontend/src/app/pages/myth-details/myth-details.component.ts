
import { Component } from '@angular/core';
import { ActivatedRoute } from '@angular/router';

@Component({
  selector: 'app-myth-details',
  templateUrl: './myth-details.component.html',
  styleUrls: ['./myth-details.component.css']
})
export class MythDetailsComponent {

  mythId: string | null = null;

  myths = [
    {
      id: 1,
      title: 'The Legend of Anubis',
      civilization: 'Egyptian',
      category: 'Afterlife',
      image: 'https://images.unsplash.com/photo-1568322445389-f64ac2515020?w=1200',
      subtitle: 'Guardian of the Dead',
      heading: 'A Guardian Between Two Worlds.',
      story: [
        'In ancient Egyptian mythology, Anubis was the god associated with mummification, burial rituals, and the protection of the dead. He was often depicted with the head of a jackal and the body of a man.',
        'Anubis guided souls through the journey into the afterlife. One of his most important duties was the weighing of the heart against the feather of Ma’at.',
        'Through his role as a protector and guide, Anubis became one of the most recognizable figures in ancient Egyptian mythology.'
      ],
      knownAs: 'God of the Afterlife',
      symbol: 'Jackal'
    },
    {
      id: 2,
      title: 'The Fall of Icarus',
      civilization: 'Greek',
      category: 'Tragedy',
      image: 'https://images.unsplash.com/photo-1462331940025-496dfbfc7564?w=1200',
      subtitle: 'The Boy Who Flew Too Close to the Sun',
      heading: 'The Price of Ambition.',
      story: [
        'Icarus was the son of the great inventor Daedalus. They were imprisoned on the island of Crete, and his father created two pairs of wings made from feathers and wax to help them escape.',
        'Before flying away, Daedalus warned his son not to fly too close to the sun, because the heat would melt the wax.',
        'Overcome with excitement, Icarus flew higher and higher. The sun melted his wings, and he fell into the sea. His story became a timeless warning about pride and ignoring wise advice.'
      ],
      knownAs: 'The Boy Who Flew Too High',
      symbol: 'Wings'
    },
    {
      id: 3,
      title: 'The World Tree',
      civilization: 'Norse',
      category: 'Cosmos',
      image: 'https://images.unsplash.com/photo-1511497584788-876760111969?w=1200',
      subtitle: 'The Tree That Connects Nine Worlds',
      heading: 'The Roots of the Universe.',
      story: [
        'Yggdrasil is the immense sacred tree in Norse mythology. Its branches and roots connect the nine worlds, including the realms of gods, humans, and giants.',
        'The tree stands at the center of the Norse cosmos and represents the connection between all forms of existence.',
        'Many mythical creatures are associated with Yggdrasil, making it one of the most important symbols in Norse mythology.'
      ],
      knownAs: 'The World Tree',
      symbol: 'Sacred Tree'
    },
    {
      id: 4,
      title: 'The Tale of Amaterasu',
      civilization: 'Japanese',
      category: 'Deities',
      image: 'https://images.unsplash.com/photo-1493976040374-85c8e12f0c0e?w=1200',
      subtitle: 'The Goddess of the Sun',
      heading: 'The Light That Returned to the World.',
      story: [
        'Amaterasu is the Japanese goddess of the sun and one of the most important deities in Shinto mythology.',
        'According to legend, she once hid inside a heavenly cave after a conflict with her brother Susanoo, causing the world to fall into darkness.',
        'The other gods eventually managed to bring her out of the cave, restoring light and balance to the world.'
      ],
      knownAs: 'Sun Goddess',
      symbol: 'The Sun'
    },
    {
      id: 5,
      title: 'The Labyrinth of Minos',
      civilization: 'Greek',
      category: 'Mystery',
      image: 'https://images.unsplash.com/photo-1518709268805-4e9042af9f23?w=1200',
      subtitle: 'The Maze of the Minotaur',
      heading: 'Lost Within the Labyrinth.',
      story: [
        'In Greek mythology, King Minos ordered the construction of a great labyrinth beneath his palace in Crete.',
        'The maze was designed by Daedalus to hold the Minotaur, a mysterious creature with the body of a man and the head of a bull.',
        'The hero Theseus eventually entered the labyrinth and defeated the Minotaur with the help of Ariadne and her thread.'
      ],
      knownAs: 'The Maze of the Minotaur',
      symbol: 'The Labyrinth'
    },
    {
      id: 6,
      title: 'The Book of Thoth',
      civilization: 'Egyptian',
      category: 'Magic',
      image: 'https://images.unsplash.com/photo-1512820790803-83ca734da794?w=1200',
      subtitle: 'The Secret of Divine Knowledge',
      heading: 'The Power of Forbidden Wisdom.',
      story: [
        'Thoth was the ancient Egyptian god of wisdom, writing, knowledge, and magic.',
        'Legends tell of a mysterious book containing powerful spells and secret knowledge of the gods.',
        'The story of the Book of Thoth became a symbol of humanity’s desire to discover knowledge beyond ordinary understanding.'
      ],
      knownAs: 'God of Wisdom',
      symbol: 'The Book'
    }
  ];

  myth: any;

  constructor(private route: ActivatedRoute) {
    this.route.paramMap.subscribe(params => {
      this.mythId = params.get('id');
      this.myth = this.myths.find(
        item => item.id === Number(this.mythId)
      );
    });
  }
}

