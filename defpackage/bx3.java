package defpackage;

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;

/* loaded from: classes.dex */
public final class bx3 extends ContentObserver {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bx3(voa voaVar, Handler handler) {
        super(handler);
        this.b = voaVar;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        switch (this.a) {
            case 0:
                return true;
            case 1:
            default:
                return super.deliverSelfNotifications();
            case 2:
                return false;
        }
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        Cursor cursor;
        Object value;
        switch (this.a) {
            case 0:
                dx3 dx3Var = (dx3) this.b;
                if (dx3Var.b && (cursor = dx3Var.c) != null && !cursor.isClosed()) {
                    dx3Var.a = dx3Var.c.requery();
                    break;
                }
                break;
            case 1:
                udd.q(bv6.I0, "ContentObserver: on content changed");
                ((bv6) this.b).e();
                break;
            default:
                udd.q("Phonebook", "contact observer onChange");
                voa voaVar = (voa) this.b;
                grd grdVar = voaVar.x0;
                do {
                    value = grdVar.getValue();
                    ((Number) value).intValue();
                } while (!grdVar.b(value, Integer.valueOf(voaVar.w0.incrementAndGet())));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bx3(dx3 dx3Var) {
        super(new Handler());
        this.b = dx3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bx3(bv6 bv6Var) {
        super(null);
        this.b = bv6Var;
    }
}
