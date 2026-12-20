public class BulitInFunctionsOnString {
    public static void main(String[] args) {
        // A->65 B->66 C->67 D->68 E->69 F->70 G->71 H->72 I->73 J->74 K->75 L->76 M->77
        // N->78 O->79 P->80 Q->81 R->82 S->83 T->84 U->85 V->86 W->87 X->88 Y->89 Z->90
        // a->97 b->98 c->99 d->100 e->101 f->102 g->103 h->104 i->105 j->106 k->107
        // l->108 m->109 n->110 o->111 p->112 q->113 r->114 s->115 t->116 u->117 v->118
        // w->119 x->120 y->121 z->122
        // comparesto function is used to compare the strings lexographically
        String s = "Mubashir";// the value of M is 77
        String s1 = "Waheed";// the value of W is 87 so after subtacting 77-87=-10
        System.out.println(s.compareTo(s1));// output is -10
        System.out.println(s1.compareTo(s));// output is 10 becuase now we comparing Waheed with Mubashir so the ascii
                                            // value of W is now greater than the ascii value of M so that's why in
                                            // output we got 10
        System.out.println(s.compareTo(s1));// if the strings are same we are comparing the answer will be zero
        String x="Mubashir waheed";
        String x1="Mubashir";
        System.out.println(x.compareTo(x1));//the output will be 7 becuase it is checking that x1 is the substring of x the characters of x1 is "Mubashir" is presnet in x but the remaining characters is not present so it print the remaining length of the x string 
        System.out.println(s1.concat(s));

    }
}
