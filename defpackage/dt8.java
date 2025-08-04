package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import org.apache.http.cookie.ClientCookie;

/* loaded from: classes2.dex */
public final class dt8 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ pec b;
    public final /* synthetic */ et8 c;

    public /* synthetic */ dt8(et8 et8Var, pec pecVar, int i) {
        this.a = i;
        this.c = et8Var;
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
                    int iO4 = gp0.o(cursorO, "message_id");
                    int iO5 = gp0.o(cursorO, "chat_id");
                    int iO6 = gp0.o(cursorO, "attach_id");
                    int iO7 = gp0.o(cursorO, "video_quality");
                    int iO8 = gp0.o(cursorO, "video_start_trim_position");
                    int iO9 = gp0.o(cursorO, "video_end_trim_position");
                    int iO10 = gp0.o(cursorO, "mute");
                    ArrayList arrayList = new ArrayList(cursorO.getCount());
                    while (cursorO.moveToNext()) {
                        ir1 ir1Var = new ir1();
                        ir1Var.a = cursorO.getLong(iO4);
                        ir1Var.b = cursorO.getLong(iO5);
                        if (cursorO.isNull(iO6)) {
                            ir1Var.c = str;
                        } else {
                            ir1Var.c = cursorO.getString(iO6);
                        }
                        if (cursorO.isNull(iO7) && cursorO.isNull(iO8) && cursorO.isNull(iO9) && cursorO.isNull(iO10)) {
                            l10Var = str;
                        } else {
                            l10 l10Var3 = new l10();
                            l10Var3.a = qjb.values()[(cursorO.isNull(iO7) ? str : Integer.valueOf(cursorO.getInt(iO7))).intValue()];
                            l10Var3.b = cursorO.getFloat(iO8);
                            l10Var3.c = cursorO.getFloat(iO9);
                            l10Var3.d = cursorO.getInt(iO10) != 0;
                            l10Var = l10Var3;
                        }
                        at8 at8Var = new at8();
                        if (cursorO.isNull(iO)) {
                            at8Var.b = str;
                        } else {
                            at8Var.b = cursorO.getString(iO);
                        }
                        int i = iO4;
                        int i2 = iO5;
                        at8Var.c = cursorO.getLong(iO2);
                        at8Var.d = gp0.w(cursorO.isNull(iO3) ? null : Integer.valueOf(cursorO.getInt(iO3)));
                        at8Var.a = ir1Var;
                        at8Var.e = l10Var;
                        arrayList.add(at8Var);
                        iO4 = i;
                        iO5 = i2;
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
                    int iO11 = gp0.o(cursorO2, ClientCookie.PATH_ATTR);
                    int iO12 = gp0.o(cursorO2, "last_modified");
                    int iO13 = gp0.o(cursorO2, "upload_type");
                    int iO14 = gp0.o(cursorO2, "message_id");
                    int iO15 = gp0.o(cursorO2, "chat_id");
                    int iO16 = gp0.o(cursorO2, "attach_id");
                    int iO17 = gp0.o(cursorO2, "video_quality");
                    int iO18 = gp0.o(cursorO2, "video_start_trim_position");
                    int iO19 = gp0.o(cursorO2, "video_end_trim_position");
                    int iO20 = gp0.o(cursorO2, "mute");
                    ArrayList arrayList2 = new ArrayList(cursorO2.getCount());
                    while (cursorO2.moveToNext()) {
                        ir1 ir1Var2 = new ir1();
                        ir1Var2.a = cursorO2.getLong(iO14);
                        ir1Var2.b = cursorO2.getLong(iO15);
                        if (cursorO2.isNull(iO16)) {
                            ir1Var2.c = str2;
                        } else {
                            ir1Var2.c = cursorO2.getString(iO16);
                        }
                        if (cursorO2.isNull(iO17) && cursorO2.isNull(iO18) && cursorO2.isNull(iO19) && cursorO2.isNull(iO20)) {
                            l10Var2 = str2;
                        } else {
                            l10 l10Var4 = new l10();
                            l10Var4.a = qjb.values()[(cursorO2.isNull(iO17) ? str2 : Integer.valueOf(cursorO2.getInt(iO17))).intValue()];
                            l10Var4.b = cursorO2.getFloat(iO18);
                            l10Var4.c = cursorO2.getFloat(iO19);
                            l10Var4.d = cursorO2.getInt(iO20) != 0;
                            l10Var2 = l10Var4;
                        }
                        at8 at8Var2 = new at8();
                        if (cursorO2.isNull(iO11)) {
                            at8Var2.b = str2;
                        } else {
                            at8Var2.b = cursorO2.getString(iO11);
                        }
                        int i3 = iO14;
                        int i4 = iO15;
                        at8Var2.c = cursorO2.getLong(iO12);
                        at8Var2.d = gp0.w(cursorO2.isNull(iO13) ? null : Integer.valueOf(cursorO2.getInt(iO13)));
                        at8Var2.a = ir1Var2;
                        at8Var2.e = l10Var2;
                        arrayList2.add(at8Var2);
                        iO14 = i3;
                        iO15 = i4;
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
