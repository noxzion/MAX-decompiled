package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class csd implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ pec b;
    public final /* synthetic */ dsd c;

    public /* synthetic */ csd(dsd dsdVar, pec pecVar, int i) {
        this.a = i;
        this.c = dsdVar;
        this.b = pecVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i;
        switch (this.a) {
            case 0:
                Long lValueOf = null;
                Cursor cursorO = this.c.a.o(this.b, null);
                try {
                    if (cursorO.moveToFirst() && !cursorO.isNull(0)) {
                        lValueOf = Long.valueOf(cursorO.getLong(0));
                    }
                    return lValueOf;
                } finally {
                }
            case 1:
                rqd rqdVar = null;
                byte[] blob = null;
                Cursor cursorO2 = this.c.a.o(this.b, null);
                try {
                    int iO = gp0.o(cursorO2, "id");
                    int iO2 = gp0.o(cursorO2, "status");
                    int iO3 = gp0.o(cursorO2, "entry");
                    int iO4 = gp0.o(cursorO2, "isCritical");
                    if (cursorO2.moveToFirst()) {
                        long j = cursorO2.getLong(iO);
                        int i2 = cursorO2.getInt(iO2);
                        if (i2 == 0) {
                            i = 1;
                        } else {
                            if (i2 != 10) {
                                throw new IllegalArgumentException("No such value " + i2 + " for LogEntryStatus");
                            }
                            i = 2;
                        }
                        if (!cursorO2.isNull(iO3)) {
                            blob = cursorO2.getBlob(iO3);
                        }
                        rqdVar = new rqd(i, j, ksd.a(blob), cursorO2.getInt(iO4) != 0);
                    }
                    return rqdVar;
                } finally {
                }
            case 2:
                Cursor cursorO3 = this.c.a.o(this.b, null);
                try {
                    ArrayList arrayList = new ArrayList(cursorO3.getCount());
                    while (cursorO3.moveToNext()) {
                        arrayList.add(cursorO3.isNull(0) ? null : Long.valueOf(cursorO3.getLong(0)));
                    }
                    return arrayList;
                } finally {
                }
            default:
                Cursor cursorO4 = this.c.a.o(this.b, null);
                try {
                    ArrayList arrayList2 = new ArrayList(cursorO4.getCount());
                    while (cursorO4.moveToNext()) {
                        arrayList2.add(cursorO4.isNull(0) ? null : Long.valueOf(cursorO4.getLong(0)));
                    }
                    return arrayList2;
                } finally {
                }
        }
    }
}
