package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class z1c implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ pec b;
    public final /* synthetic */ b2c c;

    public /* synthetic */ z1c(b2c b2cVar, pec pecVar, int i) {
        this.a = i;
        this.c = b2cVar;
        this.b = pecVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        le4 le4Var;
        wu4 wu4Var;
        xw2 xw2Var;
        le4 le4Var2;
        wu4 wu4Var2;
        xw2 xw2Var2;
        le4 le4Var3;
        wu4 wu4Var3;
        xw2 xw2Var3;
        le4 le4Var4;
        wu4 wu4Var4;
        xw2 xw2Var4;
        le4 le4Var5;
        wu4 wu4Var5;
        xw2 xw2Var5;
        switch (this.a) {
            case 0:
                Integer numValueOf = null;
                Cursor cursorO = this.c.a.o(this.b, null);
                try {
                    int iO = gp0.o(cursorO, "id");
                    int iO2 = gp0.o(cursorO, "recent_type");
                    int iO3 = gp0.o(cursorO, "recent_time");
                    int iO4 = gp0.o(cursorO, "server_id");
                    int iO5 = gp0.o(cursorO, "sticker_id");
                    int iO6 = gp0.o(cursorO, "emoji");
                    int iO7 = gp0.o(cursorO, "gif");
                    int iO8 = gp0.o(cursorO, "gif_id");
                    if (cursorO.moveToFirst()) {
                        if (cursorO.isNull(iO5)) {
                            le4Var = null;
                        } else {
                            le4Var = new le4();
                            le4Var.a = cursorO.getLong(iO5);
                        }
                        if (cursorO.isNull(iO6)) {
                            wu4Var = null;
                        } else {
                            wu4Var = new wu4();
                            if (cursorO.isNull(iO6)) {
                                wu4Var.a = null;
                            } else {
                                wu4Var.a = cursorO.getString(iO6);
                            }
                        }
                        if (cursorO.isNull(iO7) && cursorO.isNull(iO8)) {
                            xw2Var = null;
                        } else {
                            xw2Var = new xw2(6);
                            if (cursorO.isNull(iO7)) {
                                xw2Var.c = null;
                            } else {
                                xw2Var.c = cursorO.getBlob(iO7);
                            }
                            xw2Var.b = cursorO.getLong(iO8);
                        }
                        c2c c2cVar = new c2c();
                        c2cVar.a = cursorO.getLong(iO);
                        if (!cursorO.isNull(iO2)) {
                            numValueOf = Integer.valueOf(cursorO.getInt(iO2));
                        }
                        c2cVar.b = lp.L(numValueOf);
                        c2cVar.c = cursorO.getLong(iO3);
                        c2cVar.d = cursorO.getLong(iO4);
                        c2cVar.e = le4Var;
                        c2cVar.f = wu4Var;
                        c2cVar.g = xw2Var;
                        numValueOf = c2cVar;
                    }
                    cursorO.close();
                    return numValueOf;
                } finally {
                    cursorO.close();
                }
            case 1:
                Integer numValueOf2 = null;
                Cursor cursorO2 = this.c.a.o(this.b, null);
                try {
                    int iO9 = gp0.o(cursorO2, "id");
                    int iO10 = gp0.o(cursorO2, "recent_type");
                    int iO11 = gp0.o(cursorO2, "recent_time");
                    int iO12 = gp0.o(cursorO2, "server_id");
                    int iO13 = gp0.o(cursorO2, "sticker_id");
                    int iO14 = gp0.o(cursorO2, "emoji");
                    int iO15 = gp0.o(cursorO2, "gif");
                    int iO16 = gp0.o(cursorO2, "gif_id");
                    if (cursorO2.moveToFirst()) {
                        if (cursorO2.isNull(iO13)) {
                            le4Var2 = null;
                        } else {
                            le4Var2 = new le4();
                            le4Var2.a = cursorO2.getLong(iO13);
                        }
                        if (cursorO2.isNull(iO14)) {
                            wu4Var2 = null;
                        } else {
                            wu4Var2 = new wu4();
                            if (cursorO2.isNull(iO14)) {
                                wu4Var2.a = null;
                            } else {
                                wu4Var2.a = cursorO2.getString(iO14);
                            }
                        }
                        if (cursorO2.isNull(iO15) && cursorO2.isNull(iO16)) {
                            xw2Var2 = null;
                        } else {
                            xw2Var2 = new xw2(6);
                            if (cursorO2.isNull(iO15)) {
                                xw2Var2.c = null;
                            } else {
                                xw2Var2.c = cursorO2.getBlob(iO15);
                            }
                            xw2Var2.b = cursorO2.getLong(iO16);
                        }
                        c2c c2cVar2 = new c2c();
                        c2cVar2.a = cursorO2.getLong(iO9);
                        if (!cursorO2.isNull(iO10)) {
                            numValueOf2 = Integer.valueOf(cursorO2.getInt(iO10));
                        }
                        c2cVar2.b = lp.L(numValueOf2);
                        c2cVar2.c = cursorO2.getLong(iO11);
                        c2cVar2.d = cursorO2.getLong(iO12);
                        c2cVar2.e = le4Var2;
                        c2cVar2.f = wu4Var2;
                        c2cVar2.g = xw2Var2;
                        numValueOf2 = c2cVar2;
                    }
                    cursorO2.close();
                    return numValueOf2;
                } finally {
                    cursorO2.close();
                }
            case 2:
                Integer numValueOf3 = null;
                Cursor cursorO3 = this.c.a.o(this.b, null);
                try {
                    int iO17 = gp0.o(cursorO3, "id");
                    int iO18 = gp0.o(cursorO3, "recent_type");
                    int iO19 = gp0.o(cursorO3, "recent_time");
                    int iO20 = gp0.o(cursorO3, "server_id");
                    int iO21 = gp0.o(cursorO3, "sticker_id");
                    int iO22 = gp0.o(cursorO3, "emoji");
                    int iO23 = gp0.o(cursorO3, "gif");
                    int iO24 = gp0.o(cursorO3, "gif_id");
                    if (cursorO3.moveToFirst()) {
                        if (cursorO3.isNull(iO21)) {
                            le4Var3 = null;
                        } else {
                            le4Var3 = new le4();
                            le4Var3.a = cursorO3.getLong(iO21);
                        }
                        if (cursorO3.isNull(iO22)) {
                            wu4Var3 = null;
                        } else {
                            wu4Var3 = new wu4();
                            if (cursorO3.isNull(iO22)) {
                                wu4Var3.a = null;
                            } else {
                                wu4Var3.a = cursorO3.getString(iO22);
                            }
                        }
                        if (cursorO3.isNull(iO23) && cursorO3.isNull(iO24)) {
                            xw2Var3 = null;
                        } else {
                            xw2Var3 = new xw2(6);
                            if (cursorO3.isNull(iO23)) {
                                xw2Var3.c = null;
                            } else {
                                xw2Var3.c = cursorO3.getBlob(iO23);
                            }
                            xw2Var3.b = cursorO3.getLong(iO24);
                        }
                        c2c c2cVar3 = new c2c();
                        c2cVar3.a = cursorO3.getLong(iO17);
                        if (!cursorO3.isNull(iO18)) {
                            numValueOf3 = Integer.valueOf(cursorO3.getInt(iO18));
                        }
                        c2cVar3.b = lp.L(numValueOf3);
                        c2cVar3.c = cursorO3.getLong(iO19);
                        c2cVar3.d = cursorO3.getLong(iO20);
                        c2cVar3.e = le4Var3;
                        c2cVar3.f = wu4Var3;
                        c2cVar3.g = xw2Var3;
                        numValueOf3 = c2cVar3;
                    }
                    cursorO3.close();
                    return numValueOf3;
                } finally {
                    cursorO3.close();
                }
            case 3:
                Integer numValueOf4 = null;
                Cursor cursorO4 = this.c.a.o(this.b, null);
                try {
                    int iO25 = gp0.o(cursorO4, "id");
                    int iO26 = gp0.o(cursorO4, "recent_type");
                    int iO27 = gp0.o(cursorO4, "recent_time");
                    int iO28 = gp0.o(cursorO4, "server_id");
                    int iO29 = gp0.o(cursorO4, "sticker_id");
                    int iO30 = gp0.o(cursorO4, "emoji");
                    int iO31 = gp0.o(cursorO4, "gif");
                    int iO32 = gp0.o(cursorO4, "gif_id");
                    if (cursorO4.moveToFirst()) {
                        if (cursorO4.isNull(iO29)) {
                            le4Var4 = null;
                        } else {
                            le4Var4 = new le4();
                            le4Var4.a = cursorO4.getLong(iO29);
                        }
                        if (cursorO4.isNull(iO30)) {
                            wu4Var4 = null;
                        } else {
                            wu4Var4 = new wu4();
                            if (cursorO4.isNull(iO30)) {
                                wu4Var4.a = null;
                            } else {
                                wu4Var4.a = cursorO4.getString(iO30);
                            }
                        }
                        if (cursorO4.isNull(iO31) && cursorO4.isNull(iO32)) {
                            xw2Var4 = null;
                        } else {
                            xw2Var4 = new xw2(6);
                            if (cursorO4.isNull(iO31)) {
                                xw2Var4.c = null;
                            } else {
                                xw2Var4.c = cursorO4.getBlob(iO31);
                            }
                            xw2Var4.b = cursorO4.getLong(iO32);
                        }
                        c2c c2cVar4 = new c2c();
                        c2cVar4.a = cursorO4.getLong(iO25);
                        if (!cursorO4.isNull(iO26)) {
                            numValueOf4 = Integer.valueOf(cursorO4.getInt(iO26));
                        }
                        c2cVar4.b = lp.L(numValueOf4);
                        c2cVar4.c = cursorO4.getLong(iO27);
                        c2cVar4.d = cursorO4.getLong(iO28);
                        c2cVar4.e = le4Var4;
                        c2cVar4.f = wu4Var4;
                        c2cVar4.g = xw2Var4;
                        numValueOf4 = c2cVar4;
                    }
                    cursorO4.close();
                    return numValueOf4;
                } finally {
                }
            default:
                String str = null;
                Cursor cursorO5 = this.c.a.o(this.b, null);
                try {
                    int iO33 = gp0.o(cursorO5, "id");
                    int iO34 = gp0.o(cursorO5, "recent_type");
                    int iO35 = gp0.o(cursorO5, "recent_time");
                    int iO36 = gp0.o(cursorO5, "server_id");
                    int iO37 = gp0.o(cursorO5, "sticker_id");
                    int iO38 = gp0.o(cursorO5, "emoji");
                    int iO39 = gp0.o(cursorO5, "gif");
                    int iO40 = gp0.o(cursorO5, "gif_id");
                    ArrayList arrayList = new ArrayList(cursorO5.getCount());
                    while (cursorO5.moveToNext()) {
                        if (cursorO5.isNull(iO37)) {
                            le4Var5 = str;
                        } else {
                            le4 le4Var6 = new le4();
                            le4Var6.a = cursorO5.getLong(iO37);
                            le4Var5 = le4Var6;
                        }
                        if (cursorO5.isNull(iO38)) {
                            wu4Var5 = str;
                        } else {
                            wu4 wu4Var6 = new wu4();
                            if (cursorO5.isNull(iO38)) {
                                wu4Var6.a = str;
                                wu4Var5 = wu4Var6;
                            } else {
                                wu4Var6.a = cursorO5.getString(iO38);
                                wu4Var5 = wu4Var6;
                            }
                        }
                        if (cursorO5.isNull(iO39) && cursorO5.isNull(iO40)) {
                            xw2Var5 = str;
                        } else {
                            xw2 xw2Var6 = new xw2(6);
                            if (cursorO5.isNull(iO39)) {
                                xw2Var6.c = str;
                            } else {
                                xw2Var6.c = cursorO5.getBlob(iO39);
                            }
                            xw2Var6.b = cursorO5.getLong(iO40);
                            xw2Var5 = xw2Var6;
                        }
                        c2c c2cVar5 = new c2c();
                        int i = iO34;
                        c2cVar5.a = cursorO5.getLong(iO33);
                        c2cVar5.b = lp.L(cursorO5.isNull(i) ? null : Integer.valueOf(cursorO5.getInt(i)));
                        c2cVar5.c = cursorO5.getLong(iO35);
                        c2cVar5.d = cursorO5.getLong(iO36);
                        c2cVar5.e = le4Var5;
                        c2cVar5.f = wu4Var5;
                        c2cVar5.g = xw2Var5;
                        arrayList.add(c2cVar5);
                        iO34 = i;
                        str = null;
                    }
                    cursorO5.close();
                    return arrayList;
                } finally {
                }
        }
    }

    public final void finalize() {
        switch (this.a) {
            case 0:
                this.b.m();
                break;
            case 1:
                this.b.m();
                break;
            case 2:
                this.b.m();
                break;
            case 3:
                this.b.m();
                break;
            default:
                this.b.m();
                break;
        }
    }
}
