package defpackage;

import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import ru.ok.tamtam.nano.ProtoException;
import ru.ok.tamtam.nano.Protos;
import ru.ok.tamtam.nano.b;

/* loaded from: classes2.dex */
public final class ni3 {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;
    public final List f;
    public final long g;
    public final long h;
    public final li3 i;
    public final int j;
    public final mi3 k;
    public final int l;
    public final int m;
    public final List n;
    public final String o;
    public final String p;
    public final String q;
    public final long r;
    public final long s;
    public final long t;
    public final ji3 u;
    public final int[] v;

    public ni3(gi3 gi3Var) {
        this.a = gi3Var.a;
        this.b = gi3Var.d;
        this.c = gi3Var.b;
        this.d = gi3Var.c;
        this.e = gi3Var.e;
        ArrayList arrayList = new ArrayList(gi3Var.f);
        arrayList.removeIf(new ei3(0));
        arrayList.sort(Comparator.comparing(new fi3(0)));
        this.f = Collections.unmodifiableList(arrayList);
        this.g = gi3Var.g;
        this.h = gi3Var.h;
        this.i = gi3Var.i;
        this.j = gi3Var.j;
        this.k = gi3Var.k;
        this.l = gi3Var.l;
        this.m = gi3Var.m;
        this.n = gi3Var.n;
        this.o = gi3Var.o;
        this.p = gi3Var.p;
        this.q = gi3Var.q;
        this.r = gi3Var.r;
        this.s = gi3Var.s;
        this.t = gi3Var.t;
        this.u = gi3Var.u;
        this.v = gi3Var.v;
    }

    public static ni3 b(byte[] bArr) throws ProtoException {
        mi3 mi3Var;
        int i;
        byte[] bArr2 = b.a;
        try {
            Protos.Contact contact = (Protos.Contact) gr8.mergeFrom(new Protos.Contact(), bArr);
            gi3 gi3Var = new gi3();
            gi3Var.a = contact.serverId;
            gi3Var.b = contact.baseUrl;
            gi3Var.c = contact.baseRawUrl;
            gi3Var.d = contact.deviceAvatarUrl;
            gi3Var.e = contact.photoId;
            gi3Var.g = contact.lastUpdateTime;
            gi3Var.h = contact.serverPhone;
            gi3Var.m = contact.settings;
            gi3Var.o = contact.description;
            gi3Var.p = contact.link;
            gi3Var.q = contact.birthday;
            gi3Var.r = contact.lastSearchClickTime;
            gi3Var.s = contact.lastSyncTime;
            gi3Var.t = contact.lastShowingUnknownContactBar;
            gi3Var.v = contact.profileOptions;
            Protos.Contact.MenuButton menuButton = contact.menuButton;
            gi3Var.u = menuButton == null ? null : new ji3(menuButton.text);
            ArrayList arrayList = new ArrayList();
            Protos.Contact.ContactName[] contactNameArr = contact.names;
            if (contactNameArr != null && contactNameArr.length > 0) {
                for (Protos.Contact.ContactName contactName : contactNameArr) {
                    String str = contactName.name;
                    String str2 = contactName.lastName;
                    hi3 hi3Var = hi3.o;
                    int i2 = contactName.type;
                    if (i2 != 0) {
                        if (i2 == 1) {
                            hi3Var = hi3.a;
                        } else if (i2 == 2) {
                            hi3Var = hi3.b;
                        } else if (i2 == 3) {
                            hi3Var = hi3.c;
                        }
                    }
                    arrayList.add(new ii3(str, hi3Var, str2));
                }
            }
            gi3Var.f = arrayList;
            int i3 = contact.status;
            gi3Var.i = i3 != 1 ? i3 != 2 ? null : li3.b : li3.a;
            int i4 = contact.type;
            if (i4 == 0) {
                mi3Var = mi3.a;
            } else {
                if (i4 != 1) {
                    throw new IllegalArgumentException("unknown proto.type " + contact.type);
                }
                mi3Var = mi3.b;
            }
            gi3Var.k = mi3Var;
            int i5 = contact.gender;
            if (i5 == 0) {
                i = 1;
            } else if (i5 == 1) {
                i = 2;
            } else {
                if (i5 != 2) {
                    throw new IllegalArgumentException("unknown proto.gender " + contact.gender);
                }
                i = 3;
            }
            gi3Var.l = i;
            ArrayList arrayList2 = new ArrayList();
            int[] iArr = contact.options;
            if (iArr != null && iArr.length > 0) {
                int length = iArr.length;
                for (int i6 = 0; i6 < length; i6++) {
                    int i7 = iArr[i6];
                    arrayList2.add(i7 != 0 ? i7 != 1 ? i7 != 2 ? i7 != 3 ? null : ki3.o : ki3.c : ki3.b : ki3.a);
                }
            }
            gi3Var.n = arrayList2;
            return gi3Var.a();
        } catch (InvalidProtocolBufferNanoException e) {
            throw new ProtoException(e);
        }
    }

    public final boolean a() {
        List list = this.f;
        if (list.isEmpty()) {
            return true;
        }
        return ((ii3) list.get(0)).equals(ii3.e);
    }

    public final gi3 c() {
        gi3 gi3Var = new gi3();
        gi3Var.a = this.a;
        gi3Var.b = this.c;
        gi3Var.c = this.d;
        gi3Var.d = this.b;
        gi3Var.e = this.e;
        gi3Var.f = new ArrayList(this.f);
        gi3Var.g = this.g;
        gi3Var.h = this.h;
        gi3Var.i = this.i;
        gi3Var.k = this.k;
        gi3Var.l = this.l;
        gi3Var.m = this.m;
        gi3Var.n = new ArrayList(this.n);
        gi3Var.o = this.o;
        gi3Var.p = this.p;
        gi3Var.q = this.q;
        gi3Var.r = this.r;
        gi3Var.s = this.s;
        gi3Var.t = this.t;
        gi3Var.u = this.u;
        gi3Var.v = this.v;
        return gi3Var;
    }

    public final byte[] d() {
        int i;
        int i2;
        byte[] bArr = b.a;
        Protos.Contact contact = new Protos.Contact();
        contact.serverId = this.a;
        String str = this.c;
        if (str == null) {
            str = "";
        }
        contact.baseUrl = str;
        String str2 = this.d;
        if (str2 == null) {
            str2 = "";
        }
        contact.baseRawUrl = str2;
        String str3 = this.b;
        if (str3 == null) {
            str3 = "";
        }
        contact.deviceAvatarUrl = str3;
        contact.photoId = this.e;
        contact.lastUpdateTime = this.g;
        contact.serverPhone = this.h;
        contact.settings = this.m;
        String str4 = this.o;
        if (str4 == null) {
            str4 = "";
        }
        contact.description = str4;
        String str5 = this.p;
        if (str5 == null) {
            str5 = "";
        }
        contact.link = str5;
        String str6 = this.q;
        if (str6 == null) {
            str6 = "";
        }
        contact.birthday = str6;
        contact.lastSearchClickTime = this.r;
        contact.lastSyncTime = this.s;
        contact.lastShowingUnknownContactBar = this.t;
        contact.profileOptions = this.v;
        List list = this.f;
        if (!list.isEmpty()) {
            int size = list.size();
            contact.names = new Protos.Contact.ContactName[size];
            for (int i3 = 0; i3 < size; i3++) {
                ii3 ii3Var = (ii3) list.get(i3);
                Protos.Contact.ContactName contactName = new Protos.Contact.ContactName();
                String str7 = ii3Var.a;
                if (str7 == null) {
                    str7 = "";
                }
                contactName.name = str7;
                String str8 = ii3Var.b;
                if (str8 == null) {
                    str8 = "";
                }
                contactName.lastName = str8;
                int iOrdinal = ii3Var.c.ordinal();
                if (iOrdinal == 0) {
                    i2 = 1;
                } else if (iOrdinal == 1) {
                    i2 = 2;
                } else if (iOrdinal == 2) {
                    i2 = 3;
                } else {
                    if (iOrdinal != 3) {
                        throw new IncompatibleClassChangeError();
                    }
                    i2 = 0;
                }
                contactName.type = i2;
                contact.names[i3] = contactName;
            }
        }
        li3 li3Var = this.i;
        if (li3Var == null) {
            contact.status = 0;
        } else if (li3Var == li3.a) {
            contact.status = 1;
        } else {
            if (li3Var != li3.b) {
                throw new IllegalArgumentException("unknown status " + li3Var);
            }
            contact.status = 2;
        }
        int iOrdinal2 = this.k.ordinal();
        if (iOrdinal2 == 0) {
            contact.type = 0;
        } else {
            if (iOrdinal2 != 1) {
                throw new IllegalArgumentException("unknown type");
            }
            contact.type = 1;
        }
        int iT = hr1.t(this.l);
        if (iT == 0) {
            contact.gender = 0;
        } else if (iT == 1) {
            contact.gender = 1;
        } else {
            if (iT != 2) {
                throw new IllegalArgumentException("unknown type");
            }
            contact.gender = 2;
        }
        ji3 ji3Var = this.u;
        if (ji3Var != null) {
            Protos.Contact.MenuButton menuButton = new Protos.Contact.MenuButton();
            String str9 = ji3Var.a;
            menuButton.text = str9 != null ? str9 : "";
            contact.menuButton = menuButton;
        }
        List list2 = this.n;
        if (!list2.isEmpty()) {
            contact.options = new int[list2.size()];
            for (int i4 = 0; i4 < contact.options.length; i4++) {
                int iOrdinal3 = ((ki3) list2.get(i4)).ordinal();
                if (iOrdinal3 == 0) {
                    i = 0;
                } else if (iOrdinal3 == 1) {
                    i = 1;
                } else if (iOrdinal3 == 2) {
                    i = 2;
                } else {
                    if (iOrdinal3 != 3) {
                        throw new IncompatibleClassChangeError();
                    }
                    i = 3;
                }
                contact.options[i4] = i;
            }
        }
        return gr8.toByteArray(contact);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(ni3.class.getSimpleName());
        sb.append("{serverId=");
        sb.append(this.a);
        sb.append(",baseUrl=");
        sb.append(this.c);
        sb.append(",names=");
        sb.append(this.f);
        sb.append(",type=");
        sb.append(this.k);
        sb.append(",options=");
        sb.append(this.n);
        sb.append(",lastSyncTime=");
        return wn6.k(sb, this.s, "}");
    }
}
