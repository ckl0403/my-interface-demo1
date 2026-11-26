# 学生信息管理(接口与多态练习)

一个用来练习 Java **接口 + 多态 + 集合** 的小 demo。

「管理方式」被抽象成接口,具体怎么打印交给实现类决定,主流程只依赖接口 —— 以后想换一种输出方案,只要再写一个实现类即可,不用改调用方代码。

## 功能

- 通过 `StudentManger` 接口定义两种能力:打印学生信息、打印班级平均分
- `fangan1` 是接口的一个实现,逐条打印姓名 / 性别 / 分数,并计算平均分
- `StudentOpertor` 用 `static` 代码块初始化一组学生数据,持有接口引用并调用
- `Test` 是程序入口

## 目录结构

```
student-manager/
├── src/IF/
│   ├── Student.java          学生实体(姓名、性别、分数)
│   ├── StudentManger.java    接口:定义打印能力
│   ├── fangan1.java          接口实现:具体的打印方案
│   ├── fangan2.java          接口实现:预留,尚未实现
│   ├── StudentOpertor.java   组装数据 + 调用接口
│   └── Test.java             程序入口
├── .gitignore
└── README.md
```

## 如何运行

需要 JDK 8 及以上。在项目根目录执行:

```bash
# 1. 先建输出目录(JDK 8 的 javac 要求 -d 指定的目录必须已存在)
mkdir out

# 2. 编译(注意指定 UTF-8,否则中文会乱码)
javac -encoding UTF-8 -d out src/IF/*.java

# 3. 运行
java -cp out IF.Test
```

输出:

```
姓名小明
性别男
分数100.0
...
班级平均分：94.75
```

> Windows PowerShell 下如果 `-Dfile.encoding=UTF-8` 这类参数报「找不到主类」,给参数加上引号即可:
> `java "-Dfile.encoding=UTF-8" -cp out IF.Test`

## 涉及的知识点

| 知识点 | 体现位置 |
| --- | --- |
| 接口与实现 | `StudentManger` / `fangan1` |
| 多态 | `StudentOpertor` 中用接口类型持有实现类对象 |
| 封装 | `Student` 的私有字段 + getter/setter |
| 集合 | `ArrayList<Student>` 存放学生列表 |
| 静态初始化块 | `StudentOpertor` 的 `static { ... }` |

## 可以继续改进的地方

- `StudentManger` 拼写应为 `Manager`,`StudentOpertor` 应为 `Operator`(保留原样以对应练习时的写法)
- 字段名 `socer` 应为 `score`
- `fangan2` 仍然是空类,可以补成另一种输出方案(比如按分数排序后再打印)
- `StudentOpertor` 里的学生数据目前写死在代码中,可以改成从文件或控制台读入
