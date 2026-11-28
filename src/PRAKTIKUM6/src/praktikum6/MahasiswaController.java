package praktikum6;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class MahasiswaController {
    private MahasiswaView view;
    private ObservableList<Mahasiswa> data;

    public MahasiswaController(MahasiswaView view) {
        this.view = view;
        this.data = FXCollections.observableArrayList();
        loadData();
        this.view.getTableView().setItems(data);
    }

    private void loadData() {
        data.add(new Mahasiswa(1, "Zakki", "123"));
        data.add(new Mahasiswa(2, "Salsa", "124"));
        data.add(new Mahasiswa(3, "Haiqal", "124123"));
        data.add(new Mahasiswa(4, "Royyan", "1241234"));
        data.add(new Mahasiswa(5, "Raffa", "2401001"));
        data.add(new Mahasiswa(6, "Farrel", "2401002"));
        data.add(new Mahasiswa(7, "Ari", "2401003"));
        data.add(new Mahasiswa(8, "Nashry", "2401004"));
        data.add(new Mahasiswa(9, "Zainil", "2401005"));
        data.add(new Mahasiswa(10, "Natan", "2401006"));
    }

    public ObservableList<Mahasiswa> getData() {
        return data;
    }
}
