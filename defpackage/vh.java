package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class vh implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ pec b;
    public final /* synthetic */ wh c;

    public /* synthetic */ vh(wh whVar, pec pecVar, int i) {
        this.a = i;
        this.c = whVar;
        this.b = pecVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Cursor cursorO;
        switch (this.a) {
            case 0:
                cursorO = this.c.a.o(this.b, null);
                try {
                    int iO = gp0.o(cursorO, "id");
                    int iO2 = gp0.o(cursorO, "update_time");
                    int iO3 = gp0.o(cursorO, "emoji");
                    int iO4 = gp0.o(cursorO, "lottie_url");
                    int iO5 = gp0.o(cursorO, "lottie_play_url");
                    int iO6 = gp0.o(cursorO, "set_id");
                    int iO7 = gp0.o(cursorO, "icon_url");
                    ArrayList arrayList = new ArrayList(cursorO.getCount());
                    while (cursorO.moveToNext()) {
                        arrayList.add(new ii(cursorO.getLong(iO), cursorO.getLong(iO2), cursorO.isNull(iO3) ? null : cursorO.getString(iO3), cursorO.isNull(iO4) ? null : cursorO.getString(iO4), cursorO.isNull(iO5) ? null : cursorO.getString(iO5), cursorO.isNull(iO6) ? null : Long.valueOf(cursorO.getLong(iO6)), cursorO.isNull(iO7) ? null : cursorO.getString(iO7)));
                    }
                    return arrayList;
                } finally {
                }
            case 1:
                cursorO = this.c.a.o(this.b, null);
                try {
                    int iO8 = gp0.o(cursorO, "id");
                    int iO9 = gp0.o(cursorO, "update_time");
                    int iO10 = gp0.o(cursorO, "emoji");
                    int iO11 = gp0.o(cursorO, "lottie_url");
                    int iO12 = gp0.o(cursorO, "lottie_play_url");
                    int iO13 = gp0.o(cursorO, "set_id");
                    int iO14 = gp0.o(cursorO, "icon_url");
                    ArrayList arrayList2 = new ArrayList(cursorO.getCount());
                    while (cursorO.moveToNext()) {
                        arrayList2.add(new ii(cursorO.getLong(iO8), cursorO.getLong(iO9), cursorO.isNull(iO10) ? null : cursorO.getString(iO10), cursorO.isNull(iO11) ? null : cursorO.getString(iO11), cursorO.isNull(iO12) ? null : cursorO.getString(iO12), cursorO.isNull(iO13) ? null : Long.valueOf(cursorO.getLong(iO13)), cursorO.isNull(iO14) ? null : cursorO.getString(iO14)));
                    }
                    return arrayList2;
                } finally {
                }
            default:
                Integer numValueOf = null;
                cursorO = this.c.a.o(this.b, null);
                try {
                    if (cursorO.moveToFirst() && !cursorO.isNull(0)) {
                        numValueOf = Integer.valueOf(cursorO.getInt(0));
                    }
                    return numValueOf;
                } finally {
                }
        }
    }
}
