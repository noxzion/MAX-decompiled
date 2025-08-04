package defpackage;

import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class h10 {
    public long a;
    public int b;
    public int c;
    public String d;
    public long e;
    public String f;
    public String g;
    public String h;
    public List i;
    public int j;
    public long k;
    public String l;
    public boolean m;
    public int n;
    public String o;

    public i10 a() {
        if (this.i == null) {
            this.i = Collections.emptyList();
        }
        if (this.j == 0) {
            this.j = 1;
        }
        if (this.n == 0) {
            this.n = 1;
        }
        return new i10(this);
    }

    public osd b() {
        if (this.i == null) {
            this.i = Collections.emptyList();
        }
        if (this.j == 0) {
            this.j = 1;
        }
        if (this.n == 0) {
            this.n = 1;
        }
        return new osd(this);
    }
}
