package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

/* loaded from: classes2.dex */
public final class vff implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ pec b;
    public final /* synthetic */ xff c;

    public /* synthetic */ vff(xff xffVar, pec pecVar, int i) {
        this.a = i;
        this.c = xffVar;
        this.b = pecVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        Cursor cursorO;
        switch (this.a) {
            case 0:
                cursorO = this.c.a.o(this.b, null);
                try {
                    int iO = gp0.o(cursorO, "id");
                    int iO2 = gp0.o(cursorO, "user_id");
                    int iO3 = gp0.o(cursorO, "bot_id");
                    int iO4 = gp0.o(cursorO, ApiProtocol.KEY_TOKEN);
                    int iO5 = gp0.o(cursorO, "access_requested");
                    int iO6 = gp0.o(cursorO, "access_granted");
                    ArrayList arrayList = new ArrayList(cursorO.getCount());
                    while (cursorO.moveToNext()) {
                        arrayList.add(new ahf(cursorO.getLong(iO), cursorO.getLong(iO2), cursorO.getLong(iO3), cursorO.isNull(iO4) ? null : cursorO.getString(iO4), cursorO.getInt(iO5) != 0, cursorO.getInt(iO6) != 0));
                    }
                    return arrayList;
                } finally {
                }
            case 1:
                cursorO = this.c.a.o(this.b, null);
                try {
                    int iO7 = gp0.o(cursorO, "id");
                    int iO8 = gp0.o(cursorO, "user_id");
                    int iO9 = gp0.o(cursorO, "bot_id");
                    int iO10 = gp0.o(cursorO, ApiProtocol.KEY_TOKEN);
                    int iO11 = gp0.o(cursorO, "access_requested");
                    int iO12 = gp0.o(cursorO, "access_granted");
                    if (cursorO.moveToFirst()) {
                        ahfVar = new ahf(cursorO.getLong(iO7), cursorO.getLong(iO8), cursorO.getLong(iO9), cursorO.isNull(iO10) ? null : cursorO.getString(iO10), cursorO.getInt(iO11) != 0, cursorO.getInt(iO12) != 0);
                    }
                    return ahfVar;
                } finally {
                }
            default:
                String string = null;
                cursorO = this.c.a.o(this.b, null);
                try {
                    if (cursorO.moveToFirst() && !cursorO.isNull(0)) {
                        string = cursorO.getString(0);
                    }
                    return string;
                } finally {
                }
        }
    }
}
