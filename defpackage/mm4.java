package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import org.apache.http.cookie.ClientCookie;

/* loaded from: classes2.dex */
public final class mm4 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ pec b;
    public final /* synthetic */ nm4 c;

    public /* synthetic */ mm4(nm4 nm4Var, pec pecVar, int i) {
        this.a = i;
        this.c = nm4Var;
        this.b = pecVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        l10 l10Var;
        l10 l10Var2;
        switch (this.a) {
            case 0:
                String str = null;
                Cursor cursorO = this.c.a.o(this.b, null);
                try {
                    int iO = gp0.o(cursorO, ClientCookie.PATH_ATTR);
                    int iO2 = gp0.o(cursorO, "last_modified");
                    int iO3 = gp0.o(cursorO, "upload_type");
                    int iO4 = gp0.o(cursorO, "chat_id");
                    int iO5 = gp0.o(cursorO, "attach_id");
                    int iO6 = gp0.o(cursorO, "video_quality");
                    int iO7 = gp0.o(cursorO, "video_start_trim_position");
                    int iO8 = gp0.o(cursorO, "video_end_trim_position");
                    int iO9 = gp0.o(cursorO, "mute");
                    ArrayList arrayList = new ArrayList(cursorO.getCount());
                    while (cursorO.moveToNext()) {
                        String string = cursorO.isNull(iO) ? str : cursorO.getString(iO);
                        long j = cursorO.getLong(iO2);
                        int iW = gp0.w(cursorO.isNull(iO3) ? str : Integer.valueOf(cursorO.getInt(iO3)));
                        zl4 zl4Var = new zl4(cursorO.getLong(iO4), cursorO.isNull(iO5) ? str : cursorO.getString(iO5));
                        if (cursorO.isNull(iO6) && cursorO.isNull(iO7) && cursorO.isNull(iO8) && cursorO.isNull(iO9)) {
                            l10Var = null;
                        } else {
                            l10 l10Var3 = new l10();
                            l10Var3.a = qjb.values()[(cursorO.isNull(iO6) ? null : Integer.valueOf(cursorO.getInt(iO6))).intValue()];
                            l10Var3.b = cursorO.getFloat(iO7);
                            l10Var3.c = cursorO.getFloat(iO8);
                            l10Var3.d = cursorO.getInt(iO9) != 0;
                            l10Var = l10Var3;
                        }
                        arrayList.add(new hm4(zl4Var, string, j, iW, l10Var));
                        str = null;
                    }
                    cursorO.close();
                    return arrayList;
                } finally {
                }
            default:
                String str2 = null;
                Cursor cursorO2 = this.c.a.o(this.b, null);
                try {
                    int iO10 = gp0.o(cursorO2, ClientCookie.PATH_ATTR);
                    int iO11 = gp0.o(cursorO2, "last_modified");
                    int iO12 = gp0.o(cursorO2, "upload_type");
                    int iO13 = gp0.o(cursorO2, "chat_id");
                    int iO14 = gp0.o(cursorO2, "attach_id");
                    int iO15 = gp0.o(cursorO2, "video_quality");
                    int iO16 = gp0.o(cursorO2, "video_start_trim_position");
                    int iO17 = gp0.o(cursorO2, "video_end_trim_position");
                    int iO18 = gp0.o(cursorO2, "mute");
                    ArrayList arrayList2 = new ArrayList(cursorO2.getCount());
                    while (cursorO2.moveToNext()) {
                        String string2 = cursorO2.isNull(iO10) ? str2 : cursorO2.getString(iO10);
                        long j2 = cursorO2.getLong(iO11);
                        int iW2 = gp0.w(cursorO2.isNull(iO12) ? str2 : Integer.valueOf(cursorO2.getInt(iO12)));
                        zl4 zl4Var2 = new zl4(cursorO2.getLong(iO13), cursorO2.isNull(iO14) ? str2 : cursorO2.getString(iO14));
                        if (cursorO2.isNull(iO15) && cursorO2.isNull(iO16) && cursorO2.isNull(iO17) && cursorO2.isNull(iO18)) {
                            l10Var2 = null;
                        } else {
                            l10 l10Var4 = new l10();
                            l10Var4.a = qjb.values()[(cursorO2.isNull(iO15) ? null : Integer.valueOf(cursorO2.getInt(iO15))).intValue()];
                            l10Var4.b = cursorO2.getFloat(iO16);
                            l10Var4.c = cursorO2.getFloat(iO17);
                            l10Var4.d = cursorO2.getInt(iO18) != 0;
                            l10Var2 = l10Var4;
                        }
                        arrayList2.add(new hm4(zl4Var2, string2, j2, iW2, l10Var2));
                        str2 = null;
                    }
                    cursorO2.close();
                    return arrayList2;
                } finally {
                }
        }
    }

    public final void finalize() {
        switch (this.a) {
            case 0:
                this.b.m();
                break;
            default:
                this.b.m();
                break;
        }
    }
}
