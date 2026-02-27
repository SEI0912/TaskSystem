package jp.gihyo.pro.tasklist;

import jp.gihyo.pro.tasklist.TaskListDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Controller
public class HomeController {
    private final TaskListDao dao;

    record TaskItem(String id,String task,String deadline,boolean done){}
    private List<TaskItem> taskItems = new ArrayList<>();

    @Autowired
    HomeController(TaskListDao dao){
        this.dao = dao;
    }

    @RequestMapping(value="/hello")
//    @ResponseBody
    String hello(Model model){ //モデルからビューへのデータ受け渡し要員
//        return """
//                <html>
//                    <head><title>Hello</title></head>
//                    <body>
//                        <h1>Hello</h1>
//                        It works!<br>
//                        現在時刻は%sです。
//                    </body>
//                </html>
//                """.formatted(LocalDateTime.now());
        model.addAttribute("time",LocalDateTime.now());
        return "hello";
    }
    @GetMapping("/list")
    String listItems(Model model){
        taskItems = dao.findAll();
        model.addAttribute("taskList",taskItems);
        return "home";
    }
    @PostMapping("/add")
    String addItem(@RequestParam("task") String task,
                   @RequestParam("deadline") String deadline){
        String id = UUID.randomUUID().toString().substring(0,8);
        TaskItem item = new TaskItem(id,task,deadline,false);
        dao.add(item);

        return "redirect:/list";
    }
    @PostMapping("/delete")
    String deleteItem(@RequestParam("id") String id){
        dao.delete(id);
        return "redirect:/list";
    }

}
