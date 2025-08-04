package defpackage;

import android.view.View;

/* loaded from: classes.dex */
public final class u45 {
    public final /* synthetic */ int a = 1;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public Object f;

    public u45(uxa uxaVar) {
        this.f = uxaVar;
    }

    public void a() {
        this.c = this.d ? ((o57) this.f).h() : ((o57) this.f).m();
    }

    public void b(View view, int i) {
        if (this.d) {
            this.c = ((o57) this.f).o() + ((o57) this.f).c(view);
        } else {
            this.c = ((o57) this.f).f(view);
        }
        this.b = i;
    }

    public void c(View view, int i) {
        int iO = ((o57) this.f).o();
        if (iO >= 0) {
            b(view, i);
            return;
        }
        this.b = i;
        if (!this.d) {
            int iF = ((o57) this.f).f(view);
            int iM = iF - ((o57) this.f).m();
            this.c = iF;
            if (iM > 0) {
                int iH = (((o57) this.f).h() - Math.min(0, (((o57) this.f).h() - iO) - ((o57) this.f).c(view))) - (((o57) this.f).d(view) + iF);
                if (iH < 0) {
                    this.c -= Math.min(iM, -iH);
                    return;
                }
                return;
            }
            return;
        }
        int iH2 = (((o57) this.f).h() - iO) - ((o57) this.f).c(view);
        this.c = ((o57) this.f).h() - iH2;
        if (iH2 > 0) {
            int iD = this.c - ((o57) this.f).d(view);
            int iM2 = ((o57) this.f).m();
            int iMin = iD - (Math.min(((o57) this.f).f(view) - iM2, 0) + iM2);
            if (iMin < 0) {
                this.c = Math.min(iH2, -iMin) + this.c;
            }
        }
    }

    public void d(int i) {
        this.d |= i > 0;
        this.b += i;
    }

    public void e() {
        this.b = -1;
        this.c = Integer.MIN_VALUE;
        this.d = false;
        this.e = false;
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return "AnchorInfo{mPosition=" + this.b + ", mCoordinate=" + this.c + ", mLayoutFromEnd=" + this.d + ", mValid=" + this.e + '}';
            default:
                return super.toString();
        }
    }

    public u45() {
        e();
    }
}
